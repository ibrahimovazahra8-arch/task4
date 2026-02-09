package Demo;

public class task4 {

void main () {
    for (int i=1 ; i<9 ; i++) {
        System.out.println(i);
    }

    System.out.println();
        for (int i=1 ; i<=9 ; i++) {
        if (i==5) {
            break;
        }
        System.out.println(i);
    }
    System.out.println();

        for (int i=0 ; i<=9 ; i+=3) {
        if (i==6) {
            continue;
        }
        System.out.println(i);
    }
    System.out.println();
}
    }
