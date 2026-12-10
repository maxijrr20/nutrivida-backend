-- Datos clínicos del paciente: ficha, mediciones y plan alimenticio.
-- Solo los ve el propio paciente y el nutricionista que lo atiende (la API responde 403 a cualquier otro).

-- Ficha clínica: una por paciente, se crea la primera vez que el nutricionista la guarda.
CREATE TABLE ficha_clinica (
    id              SERIAL PRIMARY KEY,
    paciente_id     INT          NOT NULL UNIQUE REFERENCES usuario (id) ON DELETE RESTRICT,
    antecedentes    TEXT,                          -- enfermedades, alergias, medicamentos, hábitos
    objetivo        VARCHAR(300),                  -- ej: "Bajar 5 kg en 3 meses"
    actualizado_por INT          REFERENCES usuario (id) ON DELETE SET NULL,
    actualizado_en  TIMESTAMP    NOT NULL DEFAULT now()
);

-- Mediciones de cada control. El IMC lo calcula el servidor: peso / (talla en metros)^2.
CREATE TABLE medicion (
    id             SERIAL PRIMARY KEY,
    paciente_id    INT          NOT NULL REFERENCES usuario (id) ON DELETE RESTRICT,
    registrado_por INT          REFERENCES usuario (id) ON DELETE SET NULL,
    fecha          DATE         NOT NULL,
    peso           NUMERIC(5,1) NOT NULL CHECK (peso > 0),      -- kg
    talla          NUMERIC(4,1) NOT NULL CHECK (talla > 0),     -- cm
    cintura        NUMERIC(4,1) CHECK (cintura > 0),            -- cm (opcional)
    imc            NUMERIC(5,1) NOT NULL,
    notas          VARCHAR(500),
    creado_en      TIMESTAMP    NOT NULL DEFAULT now()
);

-- Planes alimenticios: el vigente es el de fecha más reciente.
CREATE TABLE plan_alimenticio (
    id             SERIAL PRIMARY KEY,
    paciente_id    INT          NOT NULL REFERENCES usuario (id) ON DELETE RESTRICT,
    registrado_por INT          REFERENCES usuario (id) ON DELETE SET NULL,
    fecha          DATE         NOT NULL,
    indicaciones   TEXT         NOT NULL,
    creado_en      TIMESTAMP    NOT NULL DEFAULT now()
);

CREATE INDEX medicion_paciente_fecha ON medicion (paciente_id, fecha);
CREATE INDEX plan_paciente_fecha ON plan_alimenticio (paciente_id, fecha);
