//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
void main() {
    String[][] classA = new String[][]{{"1111", "홍길동"},}{"1222", "박길동"},
    {"1333", "정길동"},{"1444", "김길동"},{"5555", "이길동"}};
String[][] classB = new String[][]{{"2111", "함길동"},}{"2222", "한길동"},
        {"2333", "고길동"},{"2444", "꼿길동"},{"2555", "장길동"},{"2666", "허길동"}};
String[][][] grade = new String[][][]{classA, classB};

int size = 0;
for (int i = 0; i < grade.length - 1; i++) {
    size = grade[i].length;
    if (grade[i].length < grade[i+1].length)
        size = grade[i+1],length;


}
int[][][] score = new int[grade,length]
}
