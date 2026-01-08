public class Vehiculo {

    String modelo;
    double nivelCombustible;

    public void tanquear(String modelo, double litros, double capacidad) {

        System.out.println("automovil: " + modelo);
        System.out.println("nivel actual del combustible: " + nivelCombustible);
        System.out.println("capacidad del combustible: " + capacidad);
        System.out.println("litros a ingresar: " + litros);

        double capacidadOptima = capacidad * 0.90;

        System.out.println("capacidad optima del tanque: " + capacidadOptima);

        if (litros <= capacidad * 0.50 && nivelCombustible <= capacidadOptima) {
            nivelCombustible += litros;

            if (nivelCombustible > capacidadOptima) {
                System.out.println("nivel combustible realizado, pero excede la capacidad recomendada");
            } else {
                System.out.println("nivel combustible realizado");
            }
        }else
            if (litros > capacidad * 0.50) {
                    System.out.println("no puedes cargar mas del 50% de la capacidad en una sola carga");
                }
                else {
                    System.out.println("nivel combustible no realizado");
                }
                System.out.println("nivel de combustible: " + nivelCombustible);
                System.out.println("__________________________________________");
            }

        }

