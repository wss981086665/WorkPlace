package com.aaa.supermark2;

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