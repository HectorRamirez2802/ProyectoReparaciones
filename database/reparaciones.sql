-- phpMyAdmin SQL Dump
-- Estructura de la base de datos `reparaciones`
-- Datos de ejemplo (ficticios) para pruebas locales

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `ClienteID` int(100) NOT NULL,
  `Nombre` varchar(100) NOT NULL,
  `Correo` varchar(100) NOT NULL,
  `Password` varchar(100) NOT NULL,
  `Telefono` varchar(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos de ejemplo para la tabla `cliente`
--

INSERT INTO `cliente` (`ClienteID`, `Nombre`, `Correo`, `Password`, `Telefono`) VALUES
(1, 'Cliente Demo', 'cliente1@example.com', 'demo1234', '5551234567');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tecnico`
--

CREATE TABLE `tecnico` (
  `TecnicoID` int(100) NOT NULL,
  `Nombre` varchar(100) NOT NULL,
  `Correo` varchar(100) NOT NULL,
  `Password` varchar(100) NOT NULL,
  `Telefono` varchar(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos de ejemplo para la tabla `tecnico`
--

INSERT INTO `tecnico` (`TecnicoID`, `Nombre`, `Correo`, `Password`, `Telefono`) VALUES
(1, 'Tecnico Demo', 'tecnico1@example.com', 'demo5678', '5559876543');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `trabajo`
--

CREATE TABLE `trabajo` (
  `TrabajoID` int(100) NOT NULL,
  `ClienteID` int(100) NOT NULL,
  `TecnicoID` int(100) DEFAULT NULL,
  `Descripcion` varchar(500) NOT NULL,
  `Modelo` varchar(100) NOT NULL,
  `Caracteristicas` varchar(300) NOT NULL,
  `Presupuesto` int(100) NOT NULL,
  `Solucion` varchar(100) NOT NULL,
  `Fecha_Recibido` date NOT NULL,
  `Fecha_Entregado` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos de ejemplo para la tabla `trabajo`
--

INSERT INTO `trabajo` (`TrabajoID`, `ClienteID`, `TecnicoID`, `Descripcion`, `Modelo`, `Caracteristicas`, `Presupuesto`, `Solucion`, `Fecha_Recibido`, `Fecha_Entregado`) VALUES
(1, 1, NULL, 'La bateria no funciona', 'Modelo Demo X', 'Color negro, 4gb de ram, 64gb de almacenamiento', 100, 'Pendiente', '2026-07-20', '2026-07-25');

--
-- Índices para tablas volcadas
--

ALTER TABLE `cliente`
  ADD PRIMARY KEY (`ClienteID`);

ALTER TABLE `tecnico`
  ADD PRIMARY KEY (`TecnicoID`);

ALTER TABLE `trabajo`
  ADD PRIMARY KEY (`TrabajoID`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

ALTER TABLE `cliente`
  MODIFY `ClienteID` int(100) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

ALTER TABLE `tecnico`
  MODIFY `TecnicoID` int(100) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

ALTER TABLE `trabajo`
  MODIFY `TrabajoID` int(100) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
