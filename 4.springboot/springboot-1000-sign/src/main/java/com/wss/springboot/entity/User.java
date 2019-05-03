package com.wss.springboot.entity;

import javax.persistence.*;

//使用JPA注解配置映射关系
@Entity  //告诉JPA这是一个实体类(和数据表映射的类)
@Table(name = "student")  //指定和哪个数据表连接;如果省略默认表明就是user
public class User {

    @Id  //这是一个主键
    @GeneratedValue(strategy= GenerationType.IDENTITY)  //自增组件
    private Integer id;

    @Column(name = "name",length = 50)        //这是和数据表对应的一个列
    private String name;
    @Column   //省略默认列明就是属性名
    private String gender;
    @Column
    private String idcard;
    @Column
    private String iclass;
    @Column
    private String hobby;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getIdcard() {
        return idcard;
    }

    public void setIdcard(String idcard) {
        this.idcard = idcard;
    }

    public String getIclass() {
        return iclass;
    }

    public void setIclass(String iclass) {
        this.iclass = iclass;
    }

    public String getHobby() {
        return hobby;
    }

    public void setHobby(String hobby) {
        this.hobby = hobby;
    }
}
