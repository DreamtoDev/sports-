package fanta.calcio.utility;


import java.util.Comparator;

import fanta.calcio.model.ClassificaResponse;

public class ClassificaComparator implements Comparator<ClassificaResponse>  {

	@Override
	public int compare(ClassificaResponse o1, ClassificaResponse o2) {
		int punteggio1 = o1.getPunti();
		int punteggio2 = o2.getPunti();
        if (punteggio1 == punteggio2)
            return 0;
        else if (punteggio1 < punteggio2)
            return 1;
        else
            return -1;
	}

}
