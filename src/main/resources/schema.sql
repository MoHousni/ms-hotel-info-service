-- src/main/resources/schema.sql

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
DROP TABLE IF EXISTS Bed CASCADE;
DROP TABLE IF EXISTS View CASCADE;
DROP TABLE IF EXISTS Room_Photo CASCADE;
DROP TABLE IF EXISTS Checkin_Instruction CASCADE;

-- Create Hotel table (main entity)
CREATE TABLE Hotel (
                       id BIGSERIAL PRIMARY KEY,
                       hotel_id BIGINT,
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
                         id BIGSERIAL PRIMARY KEY,
                         hotel_id BIGINT NOT NULL,
                         address VARCHAR(500),
                         city VARCHAR(255),
                         state VARCHAR(255),
                         country VARCHAR(255),
                         postal_code VARCHAR(20),
                         CONSTRAINT fk_address_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(id) ON DELETE CASCADE
);

-- Create Policy table
CREATE TABLE Policy (
                        id BIGSERIAL PRIMARY KEY,
                        hotel_id BIGINT NOT NULL,
                        policy_type VARCHAR(100),
                        name VARCHAR(255),
                        description TEXT,
                        child_allowed VARCHAR(10),
                        pet_allowed VARCHAR(10),
                        parking VARCHAR(255),
                        CONSTRAINT fk_policy_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(id) ON DELETE CASCADE
);

-- Create checkin table
CREATE TABLE Checkin_Info (
                             id BIGSERIAL PRIMARY KEY,
                             hotel_id BIGINT NOT NULL,
                             checkin_start VARCHAR(10),
                             checkin_end VARCHAR(10),
                             checkout VARCHAR(10),
                             special_instructions TEXT,
                             CONSTRAINT fk_checkin_info_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(id) ON DELETE CASCADE
);

-- Create Facility table
CREATE TABLE Facility (
                          id BIGSERIAL PRIMARY KEY,
                          facility_id BIGINT NOT NULL,
                          name VARCHAR(255) NOT NULL
);

-- Create Hotel_Facility junction table (many-to-many)
CREATE TABLE Hotel_Facility (
                                id BIGSERIAL PRIMARY KEY,
                                hotel_id BIGINT NOT NULL,
                                facility_id BIGINT NOT NULL,
                                CONSTRAINT fk_hotel_facility_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(id) ON DELETE CASCADE,
                                CONSTRAINT fk_hotel_facility_facility FOREIGN KEY (facility_id) REFERENCES Facility(id) ON DELETE CASCADE,
                                CONSTRAINT uk_hotel_facility UNIQUE (hotel_id, facility_id)
);

-- Photos table
CREATE TABLE Hotel_Photo (
                        id SERIAL PRIMARY KEY,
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
                        CONSTRAINT fk_photo_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(id) ON DELETE CASCADE

);

-- Rooms table
CREATE TABLE Room (
                       id SERIAL PRIMARY KEY,
                       room_id BIGINT NOT NULL,
                       hotel_id BIGINT NOT NULL,
                       room_name VARCHAR(255),
                       description TEXT,
                       room_size_square INTEGER,
                       room_size_unit VARCHAR(10),
                       max_adults INTEGER,
                       max_children INTEGER,
                       max_occupancy INTEGER,
                       bed_relation VARCHAR(50),
                       CONSTRAINT fk_room_hotel FOREIGN KEY (hotel_id) REFERENCES Hotel(id) ON DELETE CASCADE

);

-- Room amenities table
CREATE TABLE Amenity (
                    id SERIAL PRIMARY KEY,
                    room_id BIGINT NOT NULL,
                    amenities_id INTEGER,
                    name VARCHAR(255),
                    sort INTEGER,
                    CONSTRAINT fk_amenity_room FOREIGN KEY (room_id) REFERENCES Room(id) ON DELETE CASCADE

);

-- Bed table
CREATE TABLE Bed (
                    id SERIAL PRIMARY KEY,
                    room_id BIGINT NOT NULL,
                    quantity INTEGER,
                    bed_type VARCHAR(100),
                    bed_size VARCHAR(100),
                    CONSTRAINT fk_bed_room FOREIGN KEY (room_id) REFERENCES Room(id) ON DELETE CASCADE

);

-- Room views table
CREATE TABLE View (
                   id SERIAL PRIMARY KEY,
                   view_id BIGINT NOT NULL ,
                   room_id BIGINT NOT NULL ,
                   view VARCHAR(100),
                   CONSTRAINT fk_view_room FOREIGN KEY (room_id) REFERENCES Room(id) ON DELETE CASCADE

);

-- Room photos table
CREATE TABLE Room_Photo (
                    id SERIAL PRIMARY KEY,
                    room_id BIGINT NOT NULL ,
                    url TEXT,
                    hd_url TEXT,
                    image_description TEXT,
                    image_class1 VARCHAR(100),
                    image_class2 VARCHAR(100),
                    main_photo BOOLEAN,
                    score DECIMAL(3, 2),
                    class_id INTEGER,
                    class_order INTEGER,
                    CONSTRAINT fk_photo_room FOREIGN KEY (room_id) REFERENCES Room(id) ON DELETE CASCADE

);

CREATE TABLE Checkin_Instruction (
                                     id BIGSERIAL PRIMARY KEY,
                                     checkin_id BIGINT NOT NULL,
                                     instruction_id BIGINT NOT NULL,
                                     instruction TEXT,
                                     CONSTRAINT fk_instruction_checkin FOREIGN KEY (checkin_id) REFERENCES Checkin_Info(id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_hotel_cupid_id ON Hotel(cupid_id);
CREATE INDEX idx_hotel_name ON Hotel(hotel_name);
CREATE INDEX idx_hotel_hotel_type_id ON Hotel(hotel_type_id);
CREATE INDEX idx_hotel_chain_id ON Hotel(chain_id);
CREATE INDEX idx_hotel_airport_code ON Hotel(airport_code);
CREATE INDEX idx_hotel_stars ON Hotel(stars);
CREATE INDEX idx_hotel_rating ON Hotel(rating);

CREATE INDEX idx_address_hotel_id ON Address(hotel_id);
CREATE INDEX idx_address_city ON Address(city);
CREATE INDEX idx_address_country ON Address(country);

CREATE INDEX idx_policy_hotel_id ON Policy(hotel_id);
CREATE INDEX idx_policy_type ON Policy(policy_type);

CREATE INDEX idx_checkin_info_hotel_id ON Checkin_Info(hotel_id);

CREATE INDEX idx_facility_name ON Facility(name);

CREATE INDEX idx_hotel_facility_hotel_id ON Hotel_Facility(hotel_id);
CREATE INDEX idx_hotel_facility_facility_id ON Hotel_Facility(facility_id);

-- Add comments for documentation
COMMENT ON TABLE Hotel IS 'Main hotel information table';
COMMENT ON TABLE Address IS 'Hotel address information';
COMMENT ON TABLE Policy IS 'Hotel policies (child, pet, parking, etc.)';
COMMENT ON TABLE Checkin_Info IS 'Hotel check-in and check-out information';
COMMENT ON TABLE Facility IS 'Available facilities/amenities';
COMMENT ON TABLE Hotel_Facility IS 'Many-to-many relationship between hotels and facilities';

COMMENT ON COLUMN Hotel.cupid_id IS 'External Cupid API hotel identifier';
COMMENT ON COLUMN Hotel.hotel_type_id IS 'Reference to hotel type classification';
COMMENT ON COLUMN Hotel.chain_id IS 'Reference to hotel chain';
COMMENT ON COLUMN Hotel.airport_code IS 'Nearest airport code';
COMMENT ON COLUMN Hotel.review_count IS 'Total number of reviews';
COMMENT ON COLUMN Hotel.markdown_description IS 'Hotel description in markdown format';

COMMENT ON COLUMN Policy.policy_type IS 'Type of policy (e.g., CANCELLATION, PAYMENT, etc.)';
COMMENT ON COLUMN Policy.child_allowed IS 'Child policy (YES/NO/CONDITIONAL)';
COMMENT ON COLUMN Policy.pet_allowed IS 'Pet policy (YES/NO/CONDITIONAL)';

COMMENT ON COLUMN Checkin_Info.checkin_start IS 'Check-in start time (HH:MM format)';
COMMENT ON COLUMN Checkin_Info.checkin_end IS 'Check-in end time (HH:MM format)';
COMMENT ON COLUMN Checkin_Info.checkout IS 'Check-out time (HH:MM format)';