-- V2_relations.sql
-- Creación de las llaves foráneas y restricciones de unicidad

-- 1. Llaves Foráneas para APPOINTMENTS
ALTER TABLE appointments
    ADD CONSTRAINT fk_appointment_pet
    FOREIGN KEY (pet_id)
    REFERENCES pets(id);

ALTER TABLE appointments
    ADD CONSTRAINT fk_appointment_veterinarian
    FOREIGN KEY (veterinarian_id)
    REFERENCES veterinarians(id);

-- 2. Llave Foránea para DIAGNOSES
-- DiagnosisEntity es el dueño de la relación 1-1
ALTER TABLE diagnoses
    ADD CONSTRAINT fk_diagnosis_appointment
    FOREIGN KEY (appointment_id)
    REFERENCES appointments(id);

-- 3. Restricciones adicionales (si es necesario)
-- La restricción UNIQUE en pets.owner_document ya está en V1.

-- Nota: Si el Veterinario y el Dueño son usuarios logeables,
-- se deberían crear FKs entre users.id y veterinarians.id / users.document y pets.owner_document.
-- Por simplicidad, aquí solo se relacionan directamente las tablas.