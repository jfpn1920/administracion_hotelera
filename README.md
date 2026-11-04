<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=260&section=header&text=Administracion%20hotelera&desc=Bienvenidos%20usuarios%20a%20mi%20proyecto&fontSize=43&fontColor=ffffff&descSize=18&fontAlignY=38&descAlignY=58&animation=fadeIn"/>

<p align="justify">Este proyecto, llamado <b>administración hotelera</b>, fue desarrollado en <b>Java</b> como un ejercicio práctico para fortalecer la lógica de programación mediante la creación de un sistema de gestión de reservas hoteleras desde la consola. El programa cuenta con un menú principal de siete opciones que permite <b>registrar, editar, listar, buscar y eliminar reservas, además de consultar un resumen de ocupación</b>. Cada reserva almacena información como el nombre del huésped, número y tipo de habitación, fechas de entrada y salida, cantidad de huéspedes, valor y estado de la reserva, utilizando ocho arreglos paralelos con una capacidad máxima de <b>10 reservas durante la ejecución</b>. Durante su desarrollo se aplicaron conceptos fundamentales de programación, como variables, arreglos, estructuras condicionales, ciclos repetitivos y estructuras de selección, además de procesos para buscar, modificar, eliminar, organizar registros y calcular acumulados. Este proyecto permite poner en práctica los conocimientos adquiridos en Java y sirve como base para desarrollar sistemas de gestión hotelera más avanzados.</p>

<h2 align="center">⚙️ Funcionamiento del menú principal</h2>

### ➕ Registrar reserva

<p align="justify">La opción <b>1) registrar reserva</b> permite almacenar una nueva reserva hotelera. Antes de realizar el registro, el sistema comprueba que la cantidad de reservas almacenadas sea menor a <b>10</b>, utilizando la condición <b>total &gt;= huespedes.length</b> para identificar si se alcanzó la capacidad máxima. Si existe espacio disponible, genera un identificador mediante la expresión <b>total + 1</b> y solicita el <b>nombre del huésped, número de habitación, tipo de habitación, fecha de entrada, fecha de salida, número de huéspedes, valor de la reserva y estado</b>. Los datos se almacenan en la posición correspondiente de sus respectivos arreglos. Finalmente, incrementa la variable <b>total</b> en uno y muestra el mensaje <b>"Reserva registrada correctamente."</b>. Si se alcanza la capacidad máxima, presenta el mensaje <b>"No hay espacio para registrar mas reservas."</b>, impidiendo agregar otro registro.</p>

### ✏️ Editar reserva

<p align="justify">La opción <b>2) editar reserva</b> permite modificar la información de una reserva registrada. Primero, el programa comprueba si existen reservas almacenadas mediante la variable <b>total</b>. Si no hay registros, muestra el mensaje <b>"No existen reservas registradas."</b>. En caso contrario, presenta una lista con el ID, huésped, habitación, tipo de habitación, fechas de entrada y salida, cantidad de huéspedes, valor y estado de cada reserva. Después, solicita el ID que se desea editar y comprueba que esté dentro del rango permitido mediante la condición <b>idBuscar &gt;= 1 &amp;&amp; idBuscar &lt;= total</b>. Si la selección es válida, obtiene la posición mediante <b>idBuscar - 1</b> y solicita nuevamente los ocho datos de la reserva, actualizando directamente los valores de los arreglos correspondientes. Finalmente, presenta el mensaje <b>"Reserva actualizada correctamente."</b>. Si el ID seleccionado no corresponde a una reserva registrada, muestra el mensaje <b>"ID no encontrada."</b>.</p>

### 📋 Listar reservas

<p align="justify">La opción <b>3) listar reservas</b> permite visualizar todas las reservas registradas actualmente en el sistema. Antes de mostrar la información, el programa comprueba si la variable <b>total</b> es igual a cero. Si no existen registros, presenta el mensaje <b>"No existen reservas registradas."</b>. Si hay reservas disponibles, utiliza un ciclo <b>for</b> para recorrer los arreglos desde la primera posición hasta la cantidad total de reservas almacenadas. Durante el recorrido, muestra el ID, nombre del huésped, número y tipo de habitación, fechas de entrada y salida, cantidad de huéspedes, valor y estado de cada reserva. Esta función facilita consultar los registros existentes sin necesidad de buscar cada reserva individualmente.</p>

### 🔎 Buscar reserva

<p align="justify">La opción <b>4) buscar reserva</b> permite localizar una reserva mediante su identificador. Primero, el programa comprueba si existen reservas registradas. Si no hay información almacenada, muestra el mensaje <b>"No existen reservas registradas."</b>. En caso contrario, solicita el ID de la reserva que se desea buscar y comprueba que se encuentre dentro del rango válido mediante la condición <b>idBusqueda &gt;= 1 &amp;&amp; idBusqueda &lt;= total</b>. Cuando el identificador es válido, obtiene la posición correspondiente utilizando <b>idBusqueda - 1</b> y muestra todos los datos de la reserva encontrada: huésped, habitación, tipo, fechas de entrada y salida, cantidad de huéspedes, valor y estado. Si el ID introducido no corresponde a una reserva registrada, presenta el mensaje <b>"ID no encontrada."</b>.</p>

### 🗑️ Eliminar reserva

<p align="justify">La opción <b>5) eliminar reserva</b> permite eliminar una reserva registrada mediante su identificador. Antes de comenzar, el programa comprueba que existan reservas almacenadas. Si no hay registros, muestra el mensaje <b>"No existen reservas registradas."</b>. Si hay información disponible, presenta una lista con los datos de todas las reservas. Después, solicita el ID que se desea eliminar y verifica que esté dentro del rango permitido mediante la condición <b>idEliminar &gt;= 1 &amp;&amp; idEliminar &lt;= total</b>. Si la reserva existe, obtiene su posición mediante <b>idEliminar - 1</b> y comienza el proceso de eliminación. Para mantener los registros organizados, utiliza un ciclo <b>for</b> controlado por la variable <b>i</b>, que desplaza una posición hacia atrás los datos de las reservas posteriores en los ocho arreglos: <b>huespedes, habitaciones, tiposHabitacion, fechasEntrada, fechasSalida, cantidadesHuespedes, valoresReservas y estados</b>. Posteriormente, disminuye la variable <b>total</b> en uno y muestra el mensaje <b>"Reserva eliminada correctamente."</b>. Si el ID seleccionado no corresponde a una reserva registrada, informa mediante el mensaje <b>"ID no encontrada."</b>.</p>

### 📊 Mostrar ocupación

<p align="justify">La opción <b>6) mostrar ocupación</b> permite consultar un resumen de las reservas registradas en el sistema. Primero, el programa comprueba si existen reservas almacenadas. Si no hay registros, muestra el mensaje <b>"No existen reservas registradas."</b>. En caso contrario, inicializa tres variables: <b>habitacionesOcupadas, huespedesRegistrados y valorTotal</b>. Después, utiliza un ciclo <b>for</b> para recorrer todas las reservas registradas. En cada repetición, incrementa <b>habitacionesOcupadas</b> en uno, acumula la cantidad de huéspedes mediante <b>cantidadesHuespedes[i]</b> y suma el valor de cada reserva mediante <b>valoresReservas[i]</b>. Finalmente, muestra un resumen con el total de reservas registradas, habitaciones ocupadas, huéspedes registrados y valor total de las reservas. Esta funcionalidad permite consultar de manera general la información acumulada del sistema.</p>

### 🚪 Salir del menú principal

<p align="justify">La opción <b>7) salir</b> está destinada a finalizar la ejecución del programa y muestra el mensaje <b>"Gracias por utilizar Administracion Hotelera."</b>. El menú principal se encuentra dentro de una estructura repetitiva <b>do-while</b>, que mantiene el programa en funcionamiento mientras se realizan las operaciones disponibles. La condición <b>opcion != 7</b> permite repetir el menú hasta que el usuario seleccione la opción 7. Cuando esto sucede, el ciclo termina y el programa cierra el objeto <b>Scanner</b> mediante la instrucción <b>entrada.close()</b>.</p>

<h2 align="center">🧠 Temas aplicados en el proyecto</h2>

### 📦 Variables

<p align="justify">En este proyecto se utilizan variables para almacenar la opción seleccionada en el menú, controlar la cantidad de reservas registradas, identificar las posiciones de los arreglos, buscar, editar y eliminar reservas, además de realizar los cálculos necesarios para mostrar el resumen de ocupación. Cada variable cumple una función específica dentro de las operaciones de administración hotelera.</p>

🔢 **Opcion:** Almacena la opción seleccionada por el usuario en el menú principal.

📊 **Total:** Controla la cantidad actual de reservas registradas.

🔄 **I:** Funciona como contador en los ciclos <b>for</b> y permite recorrer los arreglos, además de controlar el desplazamiento de los registros durante la eliminación.

🆔 **Id:** Genera el identificador de una nueva reserva mediante la expresión <b>total + 1</b>.

🔎 **IdBuscar:** Almacena el identificador introducido para seleccionar la reserva que se desea editar.

🔍 **IdBusqueda:** Almacena el identificador utilizado para buscar una reserva.

🗑️ **IdEliminar:** Almacena el identificador de la reserva que se desea eliminar.

📍 **Posicion:** Obtiene la posición correspondiente a una reserva mediante la resta de una unidad al identificador seleccionado.

🏨 **HabitacionesOcupadas:** Cuenta la cantidad de reservas registradas para mostrar el resumen de ocupación.

👥 **HuespedesRegistrados:** Acumula la cantidad de huéspedes de todas las reservas.

💰 **ValorTotal:** Acumula los valores económicos de las reservas registradas.

### 🗃️ Arreglos

<p align="justify">En este proyecto se utilizan ocho arreglos paralelos relacionados con la información de cada reserva hotelera. Cada arreglo tiene una capacidad de <b>10 posiciones</b> y utiliza el mismo índice para representar los datos correspondientes a una misma reserva. Por ejemplo, la información de una reserva almacenada en la posición <b>0</b> se encuentra distribuida entre <b>huespedes[0], habitaciones[0], tiposHabitacion[0], fechasEntrada[0], fechasSalida[0], cantidadesHuespedes[0], valoresReservas[0] y estados[0]</b>. Esta organización permite recorrer, modificar, mostrar y eliminar las reservas de manera ordenada.</p>

👤 **Huespedes[10]:** Almacena los nombres de los huéspedes registrados.

🚪 **Habitaciones[10]:** Almacena los números de las habitaciones asignadas a las reservas.

🏨 **TiposHabitacion[10]:** Almacena los tipos de habitación de cada reserva.

📅 **FechasEntrada[10]:** Almacena las fechas de entrada de los huéspedes.

📅 **FechasSalida[10]:** Almacena las fechas de salida de los huéspedes.

👥 **CantidadesHuespedes[10]:** Almacena la cantidad de huéspedes correspondientes a cada reserva.

💰 **ValoresReservas[10]:** Almacena los valores económicos de las reservas.

📌 **Estados[10]:** Almacena los estados de las reservas registradas.

### 🔀 Estructuras condicionales

<p align="justify">En este proyecto se utilizan las estructuras <b>if</b> y <b>else</b> para comprobar si existen reservas registradas antes de realizar determinadas operaciones, verificar si el sistema dispone de espacio para agregar una nueva reserva y validar que el identificador seleccionado corresponda a un registro existente. También permiten controlar las situaciones en las que el usuario introduce un identificador incorrecto. Estas condiciones permiten que el programa responda de manera diferente según el estado de los registros y el resultado de cada comprobación.</p>

### 🔄 Estructuras repetitivas

<p align="justify">En este proyecto se utilizan los ciclos <b>for</b> y <b>do-while</b>. Los ciclos <b>for</b> permiten recorrer los arreglos para mostrar las reservas, consultar sus datos y calcular los valores del resumen de ocupación. Durante la eliminación, también se utilizan para desplazar los datos de las reservas posteriores una posición hacia atrás. Por otro lado, el ciclo <b>do-while</b> mantiene activo el menú principal para que el usuario pueda ejecutar las diferentes operaciones antes de salir del programa.</p>

### 🎯 Estructura switch-case

<p align="justify">El programa evalúa el valor almacenado en la variable <b>opcion</b> mediante la estructura <b>switch-case</b> y ejecuta el bloque de instrucciones correspondiente. Cada caso representa una operación específica del sistema: <b>registrar reserva, editar reserva, listar reservas, buscar reserva, eliminar reserva, mostrar ocupación o salir</b>. También se utiliza el bloque <b>default</b> para mostrar el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las opciones definidas en el menú.</p>

### 🔢 Dimensionamiento de arreglos

<p align="justify">El programa utiliza la creación de arreglos mediante la instrucción <b>new</b> para establecer la capacidad de los espacios donde se almacena la información de las reservas. Se definieron <b>10 posiciones</b> para cada uno de los ocho arreglos, lo que permite administrar hasta 10 reservas durante la ejecución. La cantidad de posiciones ocupadas se controla mediante la variable <b>total</b>, por lo que las operaciones recorren únicamente los registros comprendidos entre la primera posición y el total actual de reservas.</p>

### 🔄 Reorganización de registros

<p align="justify">Cuando se selecciona una reserva para eliminarla, el programa utiliza un ciclo <b>for</b> que comienza en la posición seleccionada y continúa hasta <b>total - 1</b>. En cada repetición, los datos de la posición siguiente se copian sobre la posición actual en los ocho arreglos. Después, la variable <b>total</b> disminuye en uno. De esta manera, las reservas posteriores ocupan las posiciones disponibles sin dejar espacios vacíos entre los registros activos.</p>

### ➕ Contadores y acumuladores

<p align="justify">En la opción <b>mostrar ocupación</b> se utilizan contadores y acumuladores para obtener información general de las reservas. La variable <b>habitacionesOcupadas</b> incrementa su valor por cada reserva recorrida, mientras que <b>huespedesRegistrados</b> acumula la cantidad de huéspedes almacenada en el arreglo correspondiente. Por su parte, <b>valorTotal</b> suma los valores económicos de cada reserva. Estas operaciones permiten generar un resumen de la información almacenada.</p>

<h2 align="center">¿Cómo se implementaron las operaciones CRUD en el proyecto?</h2>

<p align="justify">Las operaciones <b>CRUD</b> se implementaron mediante las opciones del menú principal, permitiendo administrar las reservas registradas. La operación <b>crear</b> corresponde a <b>registrar reserva</b>, donde se introducen los datos de un nuevo huésped y su reserva; <b>leer</b> se realiza mediante las opciones <b>listar reservas y buscar reserva</b>, que permiten consultar la información almacenada; <b>actualizar</b> corresponde a <b>editar reserva</b>, donde se modifican los datos de una reserva existente; y <b>eliminar</b> se realiza mediante la opción <b>eliminar reserva</b>, que retira el registro seleccionado y reorganiza los arreglos. Adicionalmente, la opción <b>mostrar ocupación</b> permite calcular y consultar un resumen de las reservas. Estas operaciones utilizan variables, arreglos, condicionales y ciclos para gestionar la información almacenada temporalmente durante la ejecución del programa.</p>

<h2 align="center">Diagrama de flujo del proyecto</h2>

<img src="./administracion_hotelera.png" alt="diagrama de flujo de administracion hotelera" width="100%">

<h2 align="center">🛡️ Validaciones del programa</h2>

### 📭 No existen reservas registradas

<p align="justify">Esta validación se utiliza en las opciones de <b>editar, listar, buscar, eliminar y mostrar ocupación</b>. El programa comprueba si la variable <b>total</b> es igual a <b>0</b> y, si no existen reservas registradas, muestra el mensaje <b>"No existen reservas registradas."</b>. Esta comprobación evita continuar con las operaciones que necesitan información almacenada cuando no hay registros disponibles.</p>

### ⚠️ Capacidad máxima alcanzada

<p align="justify">Esta validación se utiliza durante el registro de nuevas reservas para controlar la capacidad máxima de los arreglos. El programa comprueba si <b>total &gt;= huespedes.length</b> antes de permitir agregar un nuevo registro. Si se alcanza la capacidad de <b>10 reservas</b>, muestra el mensaje <b>"No hay espacio para registrar mas reservas."</b>, impidiendo registrar más información.</p>

### ❌ Reserva no encontrada

<p align="justify">Esta validación se utiliza durante las operaciones de <b>editar, buscar y eliminar reservas</b>. El programa comprueba que el identificador introducido sea mayor o igual a <b>1</b> y menor o igual al valor de <b>total</b>. Si el identificador está dentro del rango permitido, obtiene la posición correspondiente restando una unidad al ID. En caso contrario, muestra el mensaje <b>"ID no encontrada."</b>, evitando modificar, buscar o eliminar una posición que no corresponda a una reserva registrada.</p>

### 🔢 Selección de reservas

<p align="justify">El programa utiliza los identificadores generados a partir de la cantidad de reservas registradas para seleccionar los registros que se desean editar, buscar o eliminar. Debido a que los arreglos comienzan en la posición <b>0</b>, el programa utiliza la expresión <b>ID - 1</b> para obtener la posición correspondiente. Esta operación permite relacionar el identificador mostrado al usuario con la posición real de los datos almacenados.</p>

### ⚠️ Opción inválida

<p align="justify">La estructura <b>switch-case</b> incluye el bloque <b>default</b>, que muestra el mensaje <b>"Opcion no valida."</b> cuando el usuario introduce un número que no corresponde a ninguna de las siete opciones definidas en el menú. Esta validación permite informar al usuario cuando selecciona una opción que no está disponible.</p>

<h2 align="center">🎯 Objetivo del proyecto</h2>

<p align="justify">El objetivo principal de este proyecto es fortalecer la <b>lógica de programación</b> mediante el desarrollo de un sistema de administración hotelera en <b>Java</b>. A través de su construcción se busca aplicar los conocimientos adquiridos sobre variables, arreglos paralelos, estructuras condicionales, ciclos repetitivos y estructuras de selección, integrándolos para resolver un problema de manera organizada. Además, el proyecto permite comprender cómo registrar, consultar, modificar y eliminar reservas, así como realizar cálculos mediante contadores y acumuladores para obtener un resumen de ocupación. De esta manera, se establece una base para desarrollar sistemas de gestión más completos utilizando otros lenguajes y tecnologías.</p>

<img width="100%" src="https://capsule-render.vercel.app/api?type=waving&color=0:ED8B00,100:ED8B00&height=110&section=footer&text=%C2%A9%202026%20%7C%20L%C3%B3gica%20de%20programaci%C3%B3n%20hecha%20en%20Java%20%7C%20administracion%20hotelera&fontSize=14&fontColor=FFFFFF&fontAlignY=87.5"/>