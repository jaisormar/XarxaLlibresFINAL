-- WARNING: This schema is for context only and is not meant to be run.
-- Table order and constraints may not be valid for execution.

CREATE TABLE public.alumnos (
  id_alumno bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  nombre text NOT NULL,
  apellidos text NOT NULL,
  email text UNIQUE,
  id_curso bigint,
  password text,
  CONSTRAINT alumnos_pkey PRIMARY KEY (id_alumno),
  CONSTRAINT alumnos_id_curso_fkey FOREIGN KEY (id_curso) REFERENCES public.cursos(id_curso)
);
CREATE TABLE public.alumnos_libros (
  id_alumno bigint NOT NULL,
  id_libro bigint NOT NULL,
  estado text NOT NULL CHECK (estado = ANY (ARRAY['ASIGNADO'::text, 'DEVUELTO'::text, 'PERDIDO'::text])),
  fecha_asignacion date,
  fecha_devolucion date,
  CONSTRAINT alumnos_libros_pkey PRIMARY KEY (id_alumno, id_libro),
  CONSTRAINT alumnos_libros_id_alumno_fkey FOREIGN KEY (id_alumno) REFERENCES public.alumnos(id_alumno),
  CONSTRAINT alumnos_libros_id_libro_fkey FOREIGN KEY (id_libro) REFERENCES public.libros(id_libro)
);
CREATE TABLE public.asignaturas (
  id_asignatura bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  nombre text NOT NULL,
  descripcion text,
  CONSTRAINT asignaturas_pkey PRIMARY KEY (id_asignatura)
);
CREATE TABLE public.cursos (
  id_curso bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  nombre text NOT NULL,
  descripcion text,
  CONSTRAINT cursos_pkey PRIMARY KEY (id_curso)
);
CREATE TABLE public.libros (
  id_libro bigint GENERATED ALWAYS AS IDENTITY NOT NULL,
  isbn text NOT NULL UNIQUE,
  titulo text NOT NULL,
  editorial text,
  anyo_publicacion integer,
  id_curso bigint,
  id_asignatura bigint,
  CONSTRAINT libros_pkey PRIMARY KEY (id_libro),
  CONSTRAINT libros_id_curso_fkey FOREIGN KEY (id_curso) REFERENCES public.cursos(id_curso),
  CONSTRAINT libros_id_asignatura_fkey FOREIGN KEY (id_asignatura) REFERENCES public.asignaturas(id_asignatura)
);