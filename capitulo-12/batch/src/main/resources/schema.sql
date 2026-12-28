-- Añadido: la tabla de destino de los clientes importados
CREATE TABLE clientes_proc (
  id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  email VARCHAR(200) NOT NULL
);
