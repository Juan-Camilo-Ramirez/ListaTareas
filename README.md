# *1. Diferencia entre 'var' y 'val'.*
### R/ 'VAL' es fija, es decir, cuando se le añade un valor esta no puede cambiar, por el contrario, 'VAR' es variable, es decir, que a lo largo del codigo puede cambiar de valor cuantas veces sea necesario.

# *2. Función del operador '?:'*
### R/ El operador elvis sirve para el control de valores nulos, pues este asigna un valor por defecto a una variable en caso de que esta sea nula (null).

# *3. ¿Qué genera automáticamente una clase 'data class' que una clase normal no?*
### R/ En kotlin genera toString(), equals(), hashCode() y copy('Modifica unicamente el campo que se le pida) automáticamente.

# *4. ¿Que hace el Adapter en un RecyclerView?*
### R/ El adapter es el componente central del RecyclerView, pues se encarga de conectar los datos con la interfaz.

# *5. ¿Por qué usar View Binding en lugar de findViweById?*
### R/ Por un lado 'findViewById' es propenso a errores y puede ser verboso, por esta razón, es preferible usar View Binding, pues este evita los errores pues con ayuda del archivo XML crea referencias directas para cada vista, y gracias a esto también sabe que tipo de objeto hay en cada vista, disminuyendo la probabilidad de que se generen errores y haciendo que el código sea mas limpio.
