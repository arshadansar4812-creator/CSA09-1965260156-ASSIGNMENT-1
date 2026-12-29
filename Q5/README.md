# Q5 – Apply static Members and Object Life Cycle (4 marks)

A global format helper or a pure validation method can be static because it does not depend on one object. A token sequence and registered count should **not** be static when multiple branches run: static state is shared across every instance of that class and could mix branch tokens. The implementation therefore keeps the token sequence and registration count as instance fields in each HealthCentreService. A multi-server production system would need a database transaction or another coordinated sequence generator.

Object references point to heap objects. An object remains reachable while a live reference can access it. When no reachable references remain, it becomes eligible for garbage collection; the JVM chooses when collection occurs. Assigning `null` to one reference does not make an object collectible if other references still exist.
