package servidor;

import java.util.Comparator;

public class Comparacao implements Comparator<Processo> {

    @Override
    public int compare(Processo first, Processo second) {
        return Integer.compare(first.getPidId(), second.getPidId());
    }
}
