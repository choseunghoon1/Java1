//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    //TIP 캐럿을 강조 표시된 텍스트에 놓고 <shortcut actionId="ShowIntentionActions"/>을(를) 누르면
    // IntelliJ IDEA이(가) 수정을 제안하는 것을 확인할 수 있습니다.
    IO.println(String.format("Hello and welcome!"));

    for (int i = 1; i <= 5; i++) {
        //TIP <shortcut actionId="Debug"/>을(를) 눌러 코드 디버그를 시작하세요. 1개의 <icon src="AllIcons.Debugger.Db_set_breakpoint"/> 중단점을 설정해 드렸습니다
        // 언제든 <shortcut actionId="ToggleLineBreakpoint"/>을(를) 눌러 중단점을 더 추가할 수 있습니다.
        IO.println("i = " + i);
    }
}






double circleArea(int r) {

    area = Math.PI * r * r;
    return area;
}

void display(String title, double value)

void main() throws IOException {
    Scanner keyboard = new Scanner(System.in);
    int radius;
    double area;

    radius = readData();

    area = circleArea(radius);


    System.out.print("원의 반지름 입력 : ");
    radius = keyboard.nextInt();
        if (radius > 0)

            break;
        else {
            System.out.print("ERROR : 음수 아니야 ");
            System.in.read();
        }

    area = Math.PI * radius * radius;

    display("원의 반지름", radius);
    display("원의 면적", area);

}







