package ex02;

import java.time.LocalDate;
import java.util.Scanner;


//입력 1줄 -> 결과 1줄
//입력data : 사번,이름,입사일,월급,부서번호
//출력     : 사번,이름,입사일,월급,보너스,수령액,부서명

//금액은 소수이하 두자리로 반올림
//보너스   =  근무연수에 따라 월급의 0.5% 로 계산한다
//수령액   =  월급 + 보너스
//부서명   =  10:인사,20:자재,30:총무,40:연구개발,50:생산,60:서비스

//모든기능은 class에 구현한다.
//입력data
//사번,이름,입사일,월급,부서번호
/*
100,사나,20110101,300.0,10      
200,모모,20120301,270.0,20      
300,정연,20091003,250.0,30      
400,나연,20110105,220.0,40      
500,미나,20180401,170.0,60      
600,쯔위,20150801,200.0,50      
*/
interface Ipo {
	void input();
	void process();
	void output();	
}
class Salary {
	// Field
	private int     num;
	private String  name;
	private String  day;
	private double  mpay;
	private int     cnum;
	
	private double  bonus;
	private double  pay;
	private String  dname;
	
	//Constructor
	public Salary(int num, String name, String day, double mpay, int cnum) {
		this.num = num;
		this.name = name;
		this.day = day;
		this.mpay = mpay;
		this.cnum = cnum;
	}

	
	//Method
	
	// toString
	@Override
	public String toString() {
		return "Salary [num=" + num + ", name=" + name + ", day=" + day + ", mpay=" + mpay + ", cnum=" + cnum
				+ ", bonus=" + bonus + ", pay=" + pay + "]";
	}

	// Getter Setter
	public int getNum() {
		return num;
	}


	public void setNum(int num) {
		this.num = num;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getDay() {
		return day;
	}


	public void setDay(String day) {
		this.day = day;
	}


	public double getMpay() {
		return mpay;
	}


	public void setMpay(double mpay) {
		this.mpay = mpay;
	}


	public int getCnum() {
		return cnum;
	}


	public void setCnum(int cnum) {
		this.cnum = cnum;
	}


	public double getBonus() {
		return bonus;
	}


	public void setBonus(double bonus) {
		this.bonus = bonus;
	}


	public double getPay() {
		return pay;
	}


	public void setPay(double pay) {
		this.pay = pay;
	}


	public String getDname() {
		return dname;
	}


	public void setDname(String dname) {
		this.dname = dname;
	}
	
	
}

class Office implements Ipo {
	private Salary p;
	@Override
	public void input() {
		Scanner  in    =  new Scanner(System.in);
		
		System.out.println("입력data : 사번,이름,입사일,월급,부서번호");
		String  line   =  in.nextLine();
		String [] li   =  line.split(",");
		
		int    num     =  Integer.parseInt(li[0].trim());
		String name    =  li[1].trim();
		String day     =  li[2].trim();
		double mpay    =  Double.parseDouble(li[3].trim());
		int    cnum    =  Integer.parseInt(li[4].trim());	
		
		p              =  new Salary(num, name, day, mpay, cnum);
	
	}

	@Override
	public void process() {
		int year       =  Integer.parseInt(p.getDay().substring(0, 4));
		int thisYear   =  LocalDate.now().getYear();
		int officeYear = thisYear - year;
		
		p.setBonus(p.getMpay()*(officeYear * 0.005));
		p.setPay(p.getMpay() + p.getBonus());
		
		String dname = "";
		switch(p.getCnum()) {
		case 10:  dname = "인사";      break;
		case 20:  dname = "자재";      break;
		case 30:  dname = "총무";      break;
		case 40:  dname = "연구개발";  break;
		case 50:  dname = "생산";      break;
		case 60:  dname = "서비스";    break;
		}
		p.setDname(dname);
	}

	@Override
	public void output() {
		String  title  =  "사번 이름  입사일  월급  보너스  수령액  부서명";
		String  fmt    =  "%d %s  %s %.2f %.2f   %.2f   %s";
		System.out.println(title);
		System.out.printf(fmt, p.getNum(), p.getName(), p.getDay(), p.getMpay(), p.getBonus(), p.getPay(), p.getDname());
		
	}
	
}
public class TestOffice {

	public static void main(String[] args) {
		Office  p  =  new Office();
		p.input();
		p.process();
		p.output();

	}

}
