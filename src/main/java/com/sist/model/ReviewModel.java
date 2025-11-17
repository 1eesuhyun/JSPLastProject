package com.sist.model;

import com.sist.controller.Controller;
import com.sist.controller.RequestMapping;
import com.sist.dao.ReviewDAO;
import com.sist.vo.ReviewVO;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@Controller
public class ReviewModel {
	@RequestMapping("review/review_insert.do")
	public String review_insert(HttpServletRequest requset,HttpServletResponse response)
	{
		try
		{
			requset.setCharacterEncoding("UTF-8");
		}catch(Exception ex) {}
		String msg=requset.getParameter("msg");
		String cno=requset.getParameter("cno");
		String page=requset.getParameter("page");
		String type=requset.getParameter("type");
		ReviewVO vo=new ReviewVO();
		vo.setCno(Integer.parseInt(cno));
		vo.setMsg(msg);
		vo.setType(Integer.parseInt(type));
		HttpSession session=requset.getSession();
		String id=(String)session.getAttribute("id");
		String name=(String)session.getAttribute("name");
		vo.setId(id);
		vo.setName(name);
		ReviewDAO.reviewInsert(vo);
		String url="";
		if(Integer.parseInt(type)==1)
		{
			url="redirect:../food/detail.do?fno="+cno+"&page="+page;
		}
		else
		{
			url="redirect:../recipe/detail.do?no="+cno+"&page="+page;
		}
		return url;
	}
	@RequestMapping("review/review_delete.do")
	public String review_delete(HttpServletRequest requset,HttpServletResponse response)
	{
		String no=requset.getParameter("no");
		String cno=requset.getParameter("cno");
		String page=requset.getParameter("page");
		String type=requset.getParameter("type");
		
		ReviewDAO.rereviewDelete(Integer.parseInt(no));
		String url="";
		if(Integer.parseInt(type)==1)
		{
			url="redirect:../food/detail.do?fno="+cno+"&page="+page;
		}
		else
		{
			url="redirect:../recipe/detail.do?no="+cno+"&page="+page;
		}
		return url;
	}
	@RequestMapping("review/review_update.do")
	public String review_update(HttpServletRequest requset,HttpServletResponse response)
	{
		try
		{
			requset.setCharacterEncoding("UTF-8");
		}catch(Exception ex) {}
		String msg=requset.getParameter("msg");
		String cno=requset.getParameter("cno");
		String page=requset.getParameter("page");
		String type=requset.getParameter("type");
		String no=requset.getParameter("no");
		ReviewVO vo=new ReviewVO();
		vo.setMsg(msg);
		vo.setNo(Integer.parseInt(no));
		
		ReviewDAO.reviewUpdate(vo);
		
		String url="";
		if(Integer.parseInt(type)==1)
		{
			url="redirect:../food/detail.do?fno="+cno+"&page="+page;
		}
		else
		{
			url="redirect:../recipe/detail.do?no="+cno+"&page="+page;
		}
		return url;
	}
}
