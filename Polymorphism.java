class HitungKeliling {
    public int hitung(int a, int b, int c) {
        return a + b + c;
    }

    public int hitung(int a, int b, int c, int d) {
        return a + b + c + d;
    }
}

class Pahlawan {
    public void menyerang() {
        System.out.println("Pahlawan menyerang!");
    }
}

class Spiderman extends Pahlawan {
    @Override
    public void menyerang() {
        System.out.println("Spiderman menyerang dengan jaring!");
    }
}

class Superman extends Pahlawan {
    @Override
    public void menyerang() {
        System.out.println("Superman menyerang dengan laser!");
    }
}