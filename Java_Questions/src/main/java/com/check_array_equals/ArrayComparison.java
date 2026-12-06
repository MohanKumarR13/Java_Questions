class ArrayComparison {
    public static void main(String[] args) {
        int a[] = {1, 2, 3};
        int b[] = {1, 2, 3};
        int i;

        for (i = 0; i < a.length && i < b.length; i++) {
            if (a[i] != b[i]) {
                break;
            }
        }

        if (i == a.length && i == b.length) {
            System.out.println("Arrays are Equal");
        } else {
            System.out.println("Arrays are Not Equal");
        }
    }
}
