package com.sist.dao;
import java.util.*;

import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;

import com.sist.vo.*;
import com.sist.commons.*;
public class NoticeDAO {
	private static SqlSessionFactory ssf;
	static
	{
		ssf=CreateSqlSessionFactory.getSsf();
	}
	/*
	 * <!-- 리스트 -->
		<select id="noticeListData" parameterType="int" resultType="NoticeVO">
		 SELECT no,state,name,subject,TO_CHAR(regdate,'YYYY-MM-DD') as dbday,hit
		 FROM notice
		 ORDER BY no DESC
		 OFFSET #{start} ROWS FETCH NEXT 10 ROWS ONLY
		</select>
		<!-- 총 페이지 -->
		<select id="noticeTotalPage" resultType="int">
		 SELECT CEIL(COUNT(*)/10.0)
		 FROM notice
		</select>
	 */
	public static void noticeInsert(NoticeVO vo)
	{
		try
		{
			SqlSession session=ssf.openSession(true);
			session.insert("noticeInsert",vo);
			session.close();
		}catch(Exception ex)
		{
			ex.printStackTrace();
		}
	}
	public static List<NoticeVO> noticeListData(int start)
	{
		List<NoticeVO> list=null;
		try
		{
			SqlSession session=ssf.openSession();
			list=session.selectList("noticeListData",start);
			session.close();
		}catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return list;
	}
	public static int noticeTotalPage()
	{
		int total=0;
		try
		{
			SqlSession session=ssf.openSession();
			total=session.selectOne("noticeTotalPage");
			session.close();
		}catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return total;
	}
	public static NoticeVO noticeDetailData(int no)
	{
		NoticeVO vo=null;
		try
		{
			SqlSession session=ssf.openSession();
			session.update("noticeHitIncrement",no);
			session.commit();
			vo=session.selectOne("noticeDetailData",no);
			session.close();
		}catch(Exception ex)
		{
			ex.printStackTrace();
		}
		return vo;
	}
	
}
