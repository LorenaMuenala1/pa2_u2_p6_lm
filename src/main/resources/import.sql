INSERT INTO estudiante(
    estu_id,
    estu_nombre,
    estu_apellido,
    estu_fecha_nacimiento,
    estu_genero
)
VALUES(
    nextval('seq_estudiante'),
    'Aracely',
    'Muenala',
    '2005-09-02',
    'Femenino'
);
