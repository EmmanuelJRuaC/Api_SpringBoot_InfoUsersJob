## API DE PRACTICA DE SPRINGBOOT

Los metodos que en su ruta de acceso lleven la palabra "dao" o "jpa" su diferencia es que solo es diferente en codigo, pero su funcionamiento es igual.

Rutas para acceder a la api:

1. *Metodo GET*
    - **/users/getusers/dao** | Retorna todos los usuarios de la base de datos
    - **/users/getusers/jpa** | Retorna todos los usuarios de la base de datos
    - **/users/getuserbyid/dao/{id}** | Retorna el usuario del id correspondiente
    - **/users/getuserbyid/jpa/{id}** | Retorna el usuario del id correspondiente
    - **/users/getusersbyname/dao/{name}** | Retorna el o los usuarios que los caracteres coincidan con el nombre
    - **/users/getusersbyname/jpa/{name}** | RRetorna el o los usuarios que los caracteres coincidan con el nombre
2. *Metodo POST*
    - **/users/saveuserurl/dao** | Guarda un usuario nuevo mediante el formanto URL
3. *Metodo PUT*
    - **/users/updateuserurl/dao** | Actualiza los datos del usuario en formato URL
4. *Metodo DELETE*
    - **/users/deleteuserbyid/dao/{id}** | Elimina el usuario por su id
    - **/users/deleteuserbyid/jpa/{id}** | Elimina el usuario por su id