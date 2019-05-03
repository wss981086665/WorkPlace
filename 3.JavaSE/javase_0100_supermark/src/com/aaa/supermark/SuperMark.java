import java.awt.List;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class Snacks2 implements Comparable<Snacks2>{
	String name;
	int number;
	int price;
	boolean exist = true;
	int amount;  	
	
	public Snacks2(String name, int number, int price, boolean exist, int amount) {
		this.name = name;
		this.number = number;
		this.price = price;
		this.exist = exist;
		this.amount = amount;
	}
	
	@Override
	public boolean equals(Object o) {
		// TODO 自动生成的方法存根
		Snacks2 s = (Snacks2)o;
		return this.number==s.number;
	}
	@Override
	public int hashCode() {
		// TODO 自动生成的方法存根
		return number;
	}
	@Override
	public String toString() {
		// TODO 自动生成的方法存根
		return "名称:"+name+" 编号:"+number+" 价格:"+price+" 状态:"+exist+" 库存:"+amount;
	}
	@Override
	public int compareTo(Snacks2 o) {
		// TODO 自动生成的方法存根
		if(this.number>o.number)
			return 1;
		else if(this.number<o.number)
			return -1;
		return 0;
	}	
}

public class SuperMark {
	private static Scanner in ;

	public static void shuchu(ArrayList<Snacks2> s){                //输出数组
		Iterator<Snacks2> it = s.iterator();
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}
	
	public static void muban() {
		String fozu = 
			    "                   _ooOoo_"+"\n"+
			    "                  o8888888o"+"\n"+
			    "                  88\" . \"88"+"\n"+
			    "                  (| -_- |)"+"\n"+
			    "                  O\\  =  /O"+"\n"+
			    "               ____/`---'\\____"+"\n"+
			    "             .'  \\\\|     |//  `."+"\n"+
			    "            /  \\\\|||  :  |||//  \\"+"\n"+
			    "           /  _||||| -:- |||||-  \\"+"\n"+
			    "           |   | \\\\\\  -  /// |   |"+"\n"+
			    "           | \\_|  ''\\---/''  |   |"+"\n"+
			    "           \\  .-\\__  `-`  ___/-. /"+"\n"+
			    "         ___`. .'  /--.--\\  `. . __"+"\n"+
			    "      .\"\" '<  `.___\\_<|>_/___.'  >'\"\"."+"\n"+
			    "     | | :  `- \\`.;`\\ _ /`;.`/ - ` : | |"+"\n"+
			    "     \\  \\ `-.   \\_ __\\ /__ _/   .-` /  /"+"\n"+
			    "======`-.____`-.___\\_____/___.-`____.-'======"+"\n"+
			    "                   `=---='"+"\n"+
			    "^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^"+"\n"+
			    "                 佛祖保佑       永无BUG";
		System.out.println(fozu);
		System.out.println("*****欢迎光临抚顺新天地食品杂货店*****"); //输出界面
		System.out.println("*******************************");
		System.out.println("*业务编号及功能              **");
		System.out.println("*1.查询商品信息              **");
		System.out.println("*2.顾客购买商品              **");
		System.out.println("*3.添加商品信息              **");
		System.out.println("*4.删除商品信息              **");
		System.out.println("*5.更改商品信息              **");
		System.out.println("*6.办理会员业务              **");
		System.out.println("*7.查询会员信息              **");
		System.out.println("*8.查询累计收入              **");
		System.out.println("*9.详细购买记录              **");
		System.out.println("*10.各种商品进货             **");
		System.out.println("*******************************");	
		System.out.println("请输入业务编号:");   
	}
	
	public static void xuanze(ArrayList<Snacks2> s,int b) {
		in = new Scanner(System.in);
			if(b==1) {				
				shuchu(s);
			}
			else if(b==2) {
				System.out.println("请输入要购买的商品序号:");
				int d = in.nextInt();
				System.out.println("请输入购买数量:");
				int e = in.nextInt();
				if(e>s.get(d-1).amount) {
					System.out.println("库存数量不足！请重新选择");
				}
				else {
					s.get(d-1).amount -= e;
					int need = s.get(d-1).price*e;
					System.out.println("***需付款:"+need+"元");
					int g = 1;
					System.out.print("***顾客付款:");
					int f = in.nextInt();
					while(g == 1) {					
						int zhaoling = f-need;
						
						if(zhaoling>=0) {
						     System.out.println("***"+"购买成功,找零:"+zhaoling+"元");
						     g = 0; break;
						}
						else {
							System.out.println("已付款:"+f+"元，还差"+(need-f)+"元");
							System.out.println("***付款数额不足！是否继续付款(是 1    否 0):");
							int i = in.nextInt();
							if(i==1) {
								System.out.print("***顾客补付款:");
								int h = in.nextInt();
								f += h;
							}
							else {
								System.out.println("***"+"购买失败,返款:"+f+"元");break;
							}
						}
					}
				}
			}
			else if(b==3) {
				System.out.print("请输入商品名称:");	
				String name = in.nextLine();			
				System.out.print("请输入商品价格:");	
				int price = in.nextInt();			
				System.out.print("请输入商品库存:");				
				int amount = in.nextInt();
				s.add(new Snacks2(name,s.size(),price,true,amount));
				shuchu(s);
			}
			else if(b==4) {
				System.out.println("请输入要删除的商品序号:");
				int c = in.nextInt();
				s.remove(c-1);
				for(int i=c-1; i<s.size(); i++) {
					s.get(i).number--;
				}
				System.out.println("编号:"+c+"商品删除成功");
				System.out.println("是否查询(是 1    否 0):");
				int d = in.nextInt();
				if(d==1) {
					shuchu(s);
				}
			}
			else if(b==5) {
				System.out.print("请选择需要更改的商品序号:");
				int a = in.nextInt();
				System.out.println();
				System.out.print(s.get(a).name+":请选择更改的商品属性:(1.名称2.价格3.库存)");
				int c = in.nextInt();
				if(c==1) { 
					System.out.println("输入修改后的商品名称:");
					s.get(a).name = in.nextLine();
				}
				else if(c==2) {
					System.out.println("输入修改后的商品价格:");
					s.get(a).price = in.nextInt();
				}
				else if(c==3) {
					System.out.println("输入修改后的商品库存:");
					s.get(a).price = in.nextInt();
				}else System.out.println("输入错误！");
			
			}
			else if(b==6) {
				
			}
			else if(b==7) {
				
			}
			else if(b==8) {
				
			}
			else if(b==9) {
				
			}
			System.out.println("***********************************************");	
			System.out.println("请输入业务编号:");
	}
	
	public static void main(String[] args) {
		// TODO 自动生成的方法存根
		SuperMark s = new SuperMark();
		ArrayList<Snacks2> as = new ArrayList<Snacks2>();
		as.add(new Snacks2("薯条",1,5,true,100));
		as.add(new Snacks2("可乐",2,3,true,100));
		as.add(new Snacks2("椰奶",3,9,true,100));
		as.add(new Snacks2("糖果",4,5,true,100));
		as.add(new Snacks2("牙签",5,2,true,100));
		Scanner in = new Scanner(System.in);
		muban();				
		while(in.hasNext()) {
			int b = in.nextInt();//循环操作						
			xuanze(as,b);
		}
	}

}