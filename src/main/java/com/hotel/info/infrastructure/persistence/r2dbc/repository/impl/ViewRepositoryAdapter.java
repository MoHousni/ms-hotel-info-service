package com.hotel.info.infrastructure.persistence.r2dbc.repository.impl;

import com.hotel.info.domain.model.entity.View;
import com.hotel.info.domain.port.outbound.repository.ViewRepository;
import java.util.Set;
import lombok.extern.slf4j.Slf4j;
import org.springframework.r2dbc.core.DatabaseClient;
import org.springframework.r2dbc.core.DatabaseClient.GenericExecuteSpec;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
@Slf4j
public class ViewRepositoryAdapter implements ViewRepository {

  private final DatabaseClient databaseClient;

  public ViewRepositoryAdapter(DatabaseClient databaseClient) {
    this.databaseClient = databaseClient;
  }

  @Override
  public Mono<View> save(View view) {
    return upsertView(view)
        .doOnSuccess(v -> log.debug("Successfully saved/updated view with ID: {}", v.getViewId()))
        .doOnError(error -> log.error("Failed to save view with ID: {}", view.getViewId(), error));
  }

  @Override
  public Flux<View> saveAll(Set<View> views) {
    return Flux.fromIterable(views)
               .flatMap(this::save);
  }

  private GenericExecuteSpec bindNullable(GenericExecuteSpec spec, String parameter, Object value) {
    if (value == null) {
      return spec.bindNull(parameter, Object.class);
    } else {
      return spec.bind(parameter, value);
    }
  }

  private Mono<View> upsertView(View view) {
    String upsertSql = """
        INSERT INTO View (view_id, view) 
        VALUES (:viewId, :view)
        ON CONFLICT (view_id) 
        DO UPDATE SET 
            view = EXCLUDED.view
        """;

    var spec = databaseClient.sql(upsertSql)
                             .bind("viewId", view.getViewId());

    spec = bindNullable(spec, "view", view.getView());

    return spec.fetch()
               .rowsUpdated()
               .then(Mono.just(view));
  }
}