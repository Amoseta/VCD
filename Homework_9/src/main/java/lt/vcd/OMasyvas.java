package lt.vcd;

public class OMasyvas<T> {
    private T[] array;

    @SuppressWarnings("unchecked")
    public OMasyvas(int size) {
        // Java neleidžia tiesiogiai sukurti generinio masyvo (new T[size]),
        // todėl sukuriamas Object[] masyvas ir konvertuojamas į T[]
        this.array = (T[]) new Object[size];
    }

    public void set(int index, T value) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Indeksas " + index + " yra už masyvo ribų.");
        }
        array[index] = value;
    }

    public T get(int index) throws Exception {
        if (index < 0 || index >= array.length) {
            throw new Exception("Indeksas " + index + " yra už masyvo ribų.");
        }
        return array[index];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < array.length; i++) {
            sb.append(i).append("=>");

            // Jei elementas yra String tipo, apgaubiame kabutėmis pagal pavyzdį
            if (array[i] instanceof String) {
                sb.append("\"").append(array[i]).append("\"");
            } else {
                sb.append(array[i]);
            }

            if (i < array.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    // Pavyzdinis paleidimas (testavimui)
    static void main(String[] args) {
        try {
            OMasyvas<String> masyvas = new OMasyvas<>(3);
            masyvas.set(0, "value1");
            masyvas.set(1, "value2");
            masyvas.set(2, "value3");

            System.out.println(masyvas); // Išves: [0=>"value1", 1=>"value2", 2=>"value3"]
            System.out.println("Elementas 1: " + masyvas.get(1));

            // Iššauks klaidą:
            // masyvas.get(5);
        } catch (Exception e) {
            System.out.println("Klaida: " + e.getMessage());
        }
    }
}
