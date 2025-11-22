package ar.edu.unlam.pb2.SistemaDeGestionDeCriaturas;

public class InteraccionEntreCriaturas {

	public static void interactuar(Criatura uno, Criatura dos) {

        // 1. Caso: una es ancestral → domina
        if (uno instanceof CriaturaAncestral || dos instanceof CriaturaAncestral) {
            resolverDominioAncestral(uno, dos);
            return;
        }

        // 2. Caso: comparten afinidad
        if (uno.getAfinidad() == dos.getAfinidad()) {
        	uno.modificarEnergia(10);
        	dos.modificarEnergia(10);
            return;
        }

        // 3. Caso: opuestas (agua–fuego / aire–tierra)
        if (sonOpuestas(uno.getAfinidad(), dos.getAfinidad())) {
        	uno.setEstado(EstadoEmocional.INESTABLE);
        	dos.setEstado(EstadoEmocional.INESTABLE);
            return;
        }

        // 4. Caso: no son ni iguales ni opuestas → no pasa nada
    }

    private static boolean sonOpuestas(AfinidadElemental x, AfinidadElemental y) {
        return (x == AfinidadElemental.AGUA && y == AfinidadElemental.FUEGO) ||
               (x == AfinidadElemental.FUEGO && y == AfinidadElemental.AGUA) ||
               (x == AfinidadElemental.AIRE && y == AfinidadElemental.TIERRA) ||
               (x == AfinidadElemental.TIERRA && y == AfinidadElemental.AIRE);
    }

    private static void resolverDominioAncestral(Criatura a, Criatura b) {
        Criatura ancestral = (a instanceof CriaturaAncestral) ? a : b;
        Criatura otra = (ancestral == a) ? b : a;

        ancestral.modificarEnergia(20);
        otra.modificarEnergia(-15);
    }
}
