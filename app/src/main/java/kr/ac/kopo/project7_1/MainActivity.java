package kr.ac.kopo.project7_1;

import android.graphics.Color;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity
{
    LinearLayout baseLayout; // 배경색을 변경할 레이아웃 참조 변수
    Button button1;  // 회전과 확대를 적용할 버튼 참조 변수

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // activity_main.xml을 화면에 연결
        setTitle("배경색 바꾸기");        // 앱바 타이틀 설정
        baseLayout = findViewById(R.id.baseLayout);  // XML의 baseLayout 뷰를 변수에 연결
        button1 = findViewById(R.id.button1); // XML의 button1 뷰를 변수에 연결
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu)
    {
        super.onCreateOptionsMenu(menu);
        MenuInflater mInflater = getMenuInflater(); // 메뉴 인플레이터 객체 생성
        mInflater.inflate(R.menu.menu1, menu); // menu1.xml을 옵션 메뉴로 인플레이트
        return true; // true 반환 시 메뉴가 화면에 표시됨
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item)
    {
        int id = item.getItemId();
        if (id == R.id.itemRed)
        {
            baseLayout.setBackgroundColor(Color.RED);
            return true;
        } else if (id == R.id.itemGreen)
        {
            baseLayout.setBackgroundColor(Color.GREEN);
            return true;
        } else if (id == R.id.itemBlue)
        {
            baseLayout.setBackgroundColor(Color.BLUE);
            return true;
        } else if (id == R.id.subRotate)
        {
            button1.setRotation(45);
            return true;
        } else if (id == R.id.subSize)
        {
            button1.setScaleX(2);
            return true;
        }
        return false; // 처리되지 않은 항목은 false 반환 (상위 클래스에 처리 위임)
    }
}