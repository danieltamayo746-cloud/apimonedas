-- Ejecutar este script en pgAdmin para crear la base de datos y las tablas

CREATE DATABASE apimonedas;

\c apimonedas;

CREATE TABLE moneda (
    "Id" SERIAL PRIMARY KEY,
    "Moneda" VARCHAR(100),
    "Sigla" VARCHAR(5),
    "Simbolo" VARCHAR(5),
    "Emisor" VARCHAR(100),
    "Imagen" BYTEA
);

CREATE TABLE pais (
    "Id" SERIAL PRIMARY KEY,
    "Pais" VARCHAR(50),
    "CodigoAlfa2" VARCHAR(5),
    "CodigoAlfa3" VARCHAR(5),
    "IdMoneda" INT REFERENCES moneda("Id"),
    "Mapa" BYTEA,
    "Bandera" BYTEA
);

CREATE TABLE cambiomoneda (
    "Id" SERIAL PRIMARY KEY,
    "IdMoneda" INT REFERENCES moneda("Id"),
    "Fecha" DATE,
    "Cambio" FLOAT
);
