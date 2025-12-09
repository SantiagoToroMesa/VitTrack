-- V3_settings.sql
-- Inserción de usuarios de prueba para verificar los roles (ADMIN, DUENO, VETERINARIO)
-- Contraseña simple: 'password' (Debes codificar esto en un entorno real)

-- 1. Veterinario de Prueba
INSERT INTO veterinarians (name, specialty) VALUES ('Dr. Juan Perez', 'Cardiología');

-- 2. Usuario Veterinario (ID: 1)
-- Este usuario deberá coincidir con el ID del veterinario si lo relacionaras.
INSERT INTO users (username, password, role, document)
VALUES ('vet_juan', 'password', 'ROLE_VETERINARIO', '1000000001');

-- 3. Dueño de Mascota de Prueba (Documento: 1000000002)
INSERT INTO pets (name, specie, breed, age, owner_name, owner_document, status)
VALUES ('Max', 'DOG', 'Labrador', 3, 'Dueño Pepe', '1000000002', 'active');

-- 4. Usuario Dueño (ID: 2)
INSERT INTO users (username, password, role, document)
VALUES ('dueno_pepe', 'password', 'ROLE_DUENO', '1000000002');

-- 5. Usuario Administrador (ID: 3)
INSERT INTO users (username, password, role, document)
VALUES ('admin', 'password', 'ROLE_ADMIN', '1000000003');

-- 6. Cita de prueba para el Dueño Pepe y Vet Juan
-- Esta cita será visible por el ADMIN, por el DUENO_PEPE (por owner_document), y por VET_JUAN (por veterinarian_id)
INSERT INTO appointments (pet_id, veterinarian_id, date, time, reason, state)
VALUES (
    (SELECT id FROM pets WHERE owner_document = '1000000002'), -- ID de Max
    (SELECT id FROM veterinarians WHERE name = 'Dr. Juan Perez'), -- ID de Dr. Juan
    CURRENT_DATE + INTERVAL '1' DAY, -- Cita para mañana
    '10:00:00',
    'Revisión anual',
    'CONFIRMED'
);