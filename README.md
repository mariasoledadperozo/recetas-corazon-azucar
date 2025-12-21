<img width="2749" height="317" alt="Logo_Grande" src="https://github.com/user-attachments/assets/379f7e7d-013d-4bd0-aa91-055aadad2312" />

Es una api que gestiona recetas para personas con diabetes y/o hipertensión. <br/>
Permite las acciones de agregar, obtener, editar, eliminar y filtrar. 

<h2>Tecnologias usadas</h2>
<hr/>
<ul>
  <li>Java 17</li>
  <li>SpringBoot 4</li>
  <li>Spring Data JPA</li>
  <li>MySQL</li>
  <li>Mavel</li>
</ul>

<h2>Instalación</h2>
<hr/>
<ol>
  <li>Clonar repositorio<br/>
      <i>
             git clone https://github.com/usuario/recetas-corazon-azucar.git
      </i>
  </li>
  <li>Configura la base de datos en <i>application.properties</i></li>
  <li>
      Ejecuta la app<br/>
          <i>
              mvn spring-boot:run
          </i>
  </li>
</ol>

<h2>Endpoints de la API</h2>
<hr/>
<b>GET</b> -> '/v1/api/recetas' <br/>
<b>GET by ID</b> -> '/v1/api/recetas/{id}' <br/>
<b>POST</b> -> '/v1/api/recetas/crear' <br/>
<b>PUT</b> -> '/v1/api/recetas/editar/{id}' <br/>
<b>DELETE</b> -> '/v1/api/recetas/delete/{id}' <br/>
<b>GET by filtro</b> -> '/v1/api/recetas/filtrar?etiquetas=hipertension&dificultad=facil&idioma=ES' <br/> 

<h2>JSON</h2>
<hr/>
{
  "tituloReceta": "Ensalada baja en sodio",
  "ingredientesReceta": "Lechuga, tomate, pepino",
  "descReceta": "Paso a paso",
  "idiomaReceta": "ES",
  "etiquetasReceta": "hipertension,diabetes",
  "dificultadReceta": "facil",
  "fotoReceta": "https://ejemplo.com/foto.jpg"
}

