-- Updated schema.sql - Using external IDs as primary keys

-- Drop tables in correct order (respecting foreign key dependencies)
DROP TABLE IF EXISTS Hotel_Facility CASCADE;
DROP TABLE IF EXISTS Checkin_Info CASCADE;
DROP TABLE IF EXISTS Policy CASCADE;
DROP TABLE IF EXISTS Address CASCADE;
DROP TABLE IF EXISTS Facility CASCADE;
DROP TABLE IF EXISTS Hotel CASCADE;
DROP TABLE IF EXISTS Hotel_Photo CASCADE;
DROP TABLE IF EXISTS Room CASCADE;
DROP TABLE IF EXISTS Amenity CASCADE;
DROP TABLE IF EXISTS Room_Amenity CASCADE;
DROP TABLE IF EXISTS Bed CASCADE;
DROP TABLE IF EXISTS View CASCADE;
DROP TABLE IF EXISTS Room_View CASCADE;
DROP TABLE IF EXISTS Room_Photo CASCADE;
DROP TABLE IF EXISTS Checkin_Instruction CASCADE;

-- Create Hotel table (using external hotel_id as primary key)
CREATE TABLE Hotel (
                       hotel_id BIGINT PRIMARY KEY,  -- Use external hotel_id as PK
                       cupid_id BIGINT,
                       hotel_name VARCHAR(255),
                       main_image_th VARCHAR(500),
                       hotel_type_id BIGINT,
                       hotel_type VARCHAR(255),
                       chain_id INTEGER,
                       chain VARCHAR(255),
                       latitude DOUBLE PRECISION,
                       longitude DOUBLE PRECISION,
                       phone VARCHAR(50),
                       fax VARCHAR(50),
                       email VARCHAR(255),
                       stars INTEGER,
                       airport_code VARCHAR(10),
                       rating REAL,
                       review_count BIGINT,
                       parking VARCHAR(255),
                       group_room_min INTEGER,
                       child_allowed BOOLEAN,
                       pets_allowed BOOLEAN,
                       description TEXT,
                       markdown_description TEXT,
                       important_info TEXT
);

-- Create Address table
CREATE TABLE Address (
                         hotel_id BIGINT PRIMARY KEY,  -- One-to-one with Hotel, use hotel_id as PK
                         address VARCHAR(500),
                         city VARCHAR(255),
                         state VARCHAR(255),
                         country VARCHAR(255),
                         postal_code VARCHAR(20),
                         CONSTRAINT fk_address_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(hotel_id) ON DELETE CASCADE
);

-- Create Policy table (using auto-generated ID since policies don't have external IDs)
CREATE TABLE Policy (
                        id BIGSERIAL PRIMARY KEY,
                        hotel_id BIGINT NOT NULL,
                        policy_type VARCHAR(100),
                        name VARCHAR(255),
                        description TEXT,
                        child_allowed VARCHAR(10),
                        pet_allowed VARCHAR(10),
                        parking VARCHAR(255),
                        CONSTRAINT fk_policy_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(hotel_id) ON DELETE CASCADE
);

-- Create checkin table
CREATE TABLE Checkin_Info (
                              hotel_id BIGINT PRIMARY KEY,  -- One-to-one with Hotel, use hotel_id as PK
                              checkin_start VARCHAR(10),
                              checkin_end VARCHAR(10),
                              checkout VARCHAR(10),
                              special_instructions TEXT,
                              CONSTRAINT fk_checkin_info_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(hotel_id) ON DELETE CASCADE
);

-- Create Facility table (using external facility_id as primary key)
CREATE TABLE Facility (
                          facility_id BIGINT PRIMARY KEY,  -- Use external facility_id as PK
                          name VARCHAR(255) NOT NULL
);

-- Create Hotel_Facility junction table (many-to-many)
CREATE TABLE Hotel_Facility (
                                hotel_id BIGINT NOT NULL,
                                facility_id BIGINT NOT NULL,
                                PRIMARY KEY (hotel_id, facility_id),  -- Composite primary key
                                CONSTRAINT fk_hotel_facility_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(hotel_id) ON DELETE CASCADE,
                                CONSTRAINT fk_hotel_facility_facility FOREIGN KEY (facility_id) REFERENCES Facility(facility_id) ON DELETE CASCADE
);

-- Photos table (using auto-generated ID since photos don't have meaningful external IDs)
CREATE TABLE Hotel_Photo (
                             id BIGSERIAL PRIMARY KEY,
                             hotel_id BIGINT NOT NULL,
                             url TEXT,
                             hd_url TEXT,
                             image_description TEXT,
                             image_class1 VARCHAR(100),
                             image_class2 VARCHAR(100),
                             main_photo BOOLEAN,
                             score DECIMAL(3, 2),
                             class_id INTEGER,
                             class_order INTEGER,
                             CONSTRAINT fk_photo_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(hotel_id) ON DELETE CASCADE
);

-- Rooms table (using external room_id as primary key)
CREATE TABLE Room (
                      room_id BIGINT PRIMARY KEY,  -- Use external room_id as PK
                      hotel_id BIGINT NOT NULL,
                      room_name VARCHAR(255),
                      description TEXT,
                      room_size_square INTEGER,
                      room_size_unit VARCHAR(10),
                      max_adults INTEGER,
                      max_children INTEGER,
                      max_occupancy INTEGER,
                      bed_relation VARCHAR(50),
                      CONSTRAINT fk_room_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(hotel_id) ON DELETE CASCADE
);

-- Room amenities table (using external amenities_id as primary key)
CREATE TABLE Amenity (
                         amenities_id BIGINT PRIMARY KEY,  -- Use external amenities_id as PK
                         name VARCHAR(255),
                         sort INTEGER
);

-- Bed table (using auto-generated ID since beds don't have external IDs)
CREATE TABLE Bed (
                     id BIGSERIAL PRIMARY KEY,
                     room_id BIGINT NOT NULL,
                     quantity INTEGER,
                     bed_type VARCHAR(100),
                     bed_size VARCHAR(100),
                     CONSTRAINT fk_bed_room FOREIGN KEY (room_id) REFERENCES Room(room_id) ON DELETE CASCADE
);

-- Room views table (using external view_id as primary key)
CREATE TABLE View (
                      view_id BIGINT PRIMARY KEY,  -- Use external view_id as PK
                      view VARCHAR(100)
);

-- Room photos table (using auto-generated ID since room photos don't have meaningful external IDs)
CREATE TABLE Room_Photo (
                            id BIGSERIAL PRIMARY KEY,
                            room_id BIGINT NOT NULL,
                            url TEXT,
                            hd_url TEXT,
                            image_description TEXT,
                            image_class1 VARCHAR(100),
                            image_class2 VARCHAR(100),
                            main_photo BOOLEAN,
                            score DECIMAL(3, 2),
                            class_id INTEGER,
                            class_order INTEGER,
                            CONSTRAINT fk_photo_room FOREIGN KEY (room_id) REFERENCES Room(room_id) ON DELETE CASCADE
);

-- Instructions table (using external instruction_id as primary key)
CREATE TABLE Checkin_Instruction (
                                     instruction_id BIGINT PRIMARY KEY,  -- Use external instruction_id as PK
                                     checkin_hotel_id BIGINT NOT NULL,  -- Reference to hotel since checkin is 1:1 with hotel
                                     instruction TEXT,
                                     CONSTRAINT fk_instruction_checkin FOREIGN KEY (checkin_hotel_id) REFERENCES Hotel(hotel_id) ON DELETE CASCADE
);

-- Create Room_View junction table (many-to-many)
CREATE TABLE Room_View (
                                view_id BIGINT NOT NULL,
                                room_id BIGINT NOT NULL,
                                PRIMARY KEY (view_id, room_id),  -- Composite primary key
                                CONSTRAINT fk_room_view_view FOREIGN KEY (view_id) REFERENCES View(view_id) ON DELETE CASCADE,
                                CONSTRAINT fk_room_view_room FOREIGN KEY (room_id) REFERENCES Room(room_id) ON DELETE CASCADE
);

-- Create Room_Amenity junction table (many-to-many)
CREATE TABLE Room_Amenity (
                           amenities_id BIGINT NOT NULL,
                           room_id BIGINT NOT NULL,
                           PRIMARY KEY (amenities_id, room_id),  -- Composite primary key
                           CONSTRAINT fk_room_amenity_amenity FOREIGN KEY (amenities_id) REFERENCES Amenity(amenities_id) ON DELETE CASCADE,
                           CONSTRAINT fk_room_amenity_room FOREIGN KEY (room_id) REFERENCES Room(room_id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_hotel_cupid_id ON Hotel(cupid_id);
CREATE INDEX idx_hotel_name ON Hotel(hotel_name);
CREATE INDEX idx_hotel_hotel_type_id ON Hotel(hotel_type_id);
CREATE INDEX idx_hotel_chain_id ON Hotel(chain_id);
CREATE INDEX idx_hotel_airport_code ON Hotel(airport_code);
CREATE INDEX idx_hotel_stars ON Hotel(stars);
CREATE INDEX idx_hotel_rating ON Hotel(rating);

CREATE INDEX idx_address_city ON Address(city);
CREATE INDEX idx_address_country ON Address(country);

CREATE INDEX idx_policy_hotel_id ON Policy(hotel_id);
CREATE INDEX idx_policy_type ON Policy(policy_type);

CREATE INDEX idx_facility_name ON Facility(name);

CREATE INDEX idx_hotel_facility_hotel_id ON Hotel_Facility(hotel_id);
CREATE INDEX idx_hotel_facility_facility_id ON Hotel_Facility(facility_id);

CREATE INDEX idx_room_view_view_id ON Room_View(view_id);
CREATE INDEX idx_room_view_room_id ON Room_View(room_id);

CREATE INDEX idx_room_amenity_amenities_id ON Room_Amenity(amenities_id);
CREATE INDEX idx_room_amenity_room_id ON Room_Amenity(room_id);

CREATE INDEX idx_room_hotel_id ON Room(hotel_id);
CREATE INDEX idx_bed_room_id ON Bed(room_id);

-- Add comments for documentation
COMMENT ON TABLE Hotel IS 'Main hotel information table - using external hotel_id as PK';
COMMENT ON TABLE Address IS 'Hotel address information - one-to-one with hotel';
COMMENT ON TABLE Policy IS 'Hotel policies (child, pet, parking, etc.)';
COMMENT ON TABLE Checkin_Info IS 'Hotel check-in and check-out information - one-to-one with hotel';
COMMENT ON TABLE Facility IS 'Available facilities/amenities - using external facility_id as PK';
COMMENT ON TABLE Hotel_Facility IS 'Many-to-many relationship between hotels and facilities';
COMMENT ON TABLE Room_View IS 'Many-to-many relationship between rooms and views';
COMMENT ON TABLE Room_Amenity IS 'Many-to-many relationship between rooms and amenities';
COMMENT ON TABLE Room IS 'Room information - using external room_id as PK';
COMMENT ON TABLE Amenity IS 'Room amenities - using external amenities_id as PK';
COMMENT ON TABLE View IS 'Room views - using external view_id as PK';

COMMENT ON COLUMN Hotel.hotel_id IS 'External API hotel identifier used as primary key';
COMMENT ON COLUMN Hotel.cupid_id IS 'External Cupid API hotel identifier';
COMMENT ON COLUMN Facility.facility_id IS 'External API facility identifier used as primary key';
COMMENT ON COLUMN Room.room_id IS 'External API room identifier used as primary key';
COMMENT ON COLUMN Amenity.amenities_id IS 'External API amenity identifier used as primary key';
COMMENT ON COLUMN View.view_id IS 'External API view identifier used as primary key';