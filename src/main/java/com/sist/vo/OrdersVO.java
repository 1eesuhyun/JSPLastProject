package com.sist.vo;
import java.util.*;

import lombok.Data;
/*
 *  NO      NOT NULL NUMBER        
	GNO              NUMBER        
	ID               VARCHAR2(20)  
	NAME    NOT NULL VARCHAR2(51)  
	POST    NOT NULL VARCHAR2(10)  
	ADDR1   NOT NULL VARCHAR2(100) 
	ADDR2            VARCHAR2(100) 
	MSG     NOT NULL CLOB          
	ACCOUNT          NUMBER
	REGDATE          SYSDATE
 */
@Data
public class OrdersVO {
	private int no,gno,account,price;
	private String id,name,post,addr1,addr2,msg,dbday;
	private Date regdate;
	private MemberVO mvo=new MemberVO();
	private GoodsVO gvo=new GoodsVO();
}
