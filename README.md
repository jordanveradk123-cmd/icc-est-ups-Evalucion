# Evaluacion Set y MAP

## Metodo A:FilterandSortSupplies
### Implementacion utilizada 
Primero inicialize mi metodo como Set<LabSupply>filterAndSortSupplies(List<LabSupply>supplies,int minimumStock) 
que me filtrara un un objeto y no me permitira repetidos por el Set, recibira 2 parametros una lista de supplies 
y un miniumStock siguiendo con el metodo instancia un filtro tipo TreeSet con el objetivo de que me creara un arbol internamente 
y me ordenara dentro del mismo con las codiciones que yo le pedi y las que se encontraban en el ejercicio propuesto para finalamnete 
agregar al arbol y me lo de ordenado,
se me hizo el mas optimo por que a diferenecia de los otros metodos solo este me garantiza un orden.
## Metodo B:FilterandSortSupplies
### Implementacion utilizada 
al igual que el anterior en este metodo se me hizo mas factible utilizar una instancia mapa de LinkedHashMap
porque utilize este porque siento que es el mas optimo internamente por que al momento de buscar un objeto me da una complejidad
tipo O1 ya que este me guarda segun el orden de llegada a diferencia de TreeMap que contiene padres y hijos  que me da una complejida mas cara 
este directamente me encuentra el objeto como en este ejercicio no me pedio ordenar simplemente mostrar el contenedor de HIGH
MEDIUM Y LOW a mi comprencion es el mas optimo
## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
