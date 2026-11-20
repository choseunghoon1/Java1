//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    Scanner keyboard = new Scanner(System.in);

    int a, b, c;           // Data
    double s, area;        // Information
    String result, type;   // Information

    System.out.print("첫 번째 변 a : ");
    a = keyboard.nextInt();

    System.out.print("두 번째 변 b : ");
    b = keyboard.nextInt();

    System.out.print("세 번째 변 c : ");
    c = keyboard.nextInt();

    boolean triangle = (a > 0 && b > 0 && c > 0)
            && (a + b > c && a + c > b && b + c > a);

    result = triangle ? "삼각형이 성립합니다." : "삼각형 아님";

    type = (a == b && b == c) ? "정 삼각형"
            : (a == b || a == c || b == c) ? "이등변 삼각형"
            : "일반 삼각형";

    boolean right = (a * a + b * b == c * c)
            || (a * a + c * c == b * b)
            || (b * b + c * c == a * a);

    type = right ? type + " (직각 삼각형)" : type;

    s = (a + b + c) / 2.0;
    area = Math.sqrt(s * (s - a) * (s - b) * (s - c));

    System.out.println(result);

    result = triangle
            ? String.format("삼각형의 종류 : %s\n삼각형의 면적 : %.2f ㎠", type, area)
            : "";

    System.out.println(result);
}
