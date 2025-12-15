-- 1) USUARIO
create table usuario (
  id_usuario int primary key auto_increment,
  username varchar(100) not null,
  password varchar(100) not null,
  email    varchar(150) not null unique,
  nombre   varchar(100),
  apellido varchar(100),
  telefono varchar(40),
  fecha_nacimiento date,
  pais varchar(100),
  provincia varchar(100),
  localidad varchar(100),
  tipo_usuario varchar(30),
  fecha_creacion timestamp default current_timestamp
);

-- 2) HOSPEDAJE (con columna id_usuario y su FK)
create table hospedaje (
  id_hospedaje int primary key auto_increment,
  nombre varchar(100) not null,
  descripcion varchar(500),
  capacidad_maxima int,
  direccion varchar(200),               -- <- 200 para matchear la entidad
  imagen varchar(500),
  admite_mascotas boolean,              -- <- boolean como en la entidad
  precio_por_noche decimal(11,2),
  fecha_creacion timestamp default current_timestamp,
  fecha_modificacion timestamp,
  tipo_hospedaje varchar(50),
  ciudad varchar(100),
  pais varchar(100),

  id_usuario int not null,              -- <- la columna DEBE existir antes de la FK

  constraint fk_hospedaje_usuario
    foreign key (id_usuario) references usuario(id_usuario)
);

create index ix_hospedaje_usuario on hospedaje(id_usuario);

-- 3) RESERVA (por si te sirve completo)
create table reserva (
  id_reserva int auto_increment primary key,
  id_usuario int not null,
  id_hospedaje int not null,

  fecha_check_in  date not null,
  fecha_check_out date not null,

  cant_ninos    int not null default 0,
  cant_adultos  int not null default 1,
  cant_bebes    int not null default 0,
  cant_mascotas int not null default 0,

  importe_total decimal(11,2) not null,
  fecha_creacion timestamp not null default current_timestamp,
  fecha_modificacion timestamp null,

  constraint fk_reserva_usuario   foreign key (id_usuario)   references usuario(id_usuario),
  constraint fk_reserva_hospedaje foreign key (id_hospedaje) references hospedaje(id_hospedaje)
);
