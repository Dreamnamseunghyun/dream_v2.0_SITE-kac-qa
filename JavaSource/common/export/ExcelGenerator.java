package common.export;

import java.io.IOException;
import java.net.URLDecoder;

import javax.servlet.http.*;

import  common.export.com.dhtmlx.xml2excel.ExcelWriter;


@SuppressWarnings("serial")
public class ExcelGenerator extends HttpServlet {

	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		String xml = req.getParameter("grid_xml");
		String fileName = req.getParameter("fileName");
		xml = URLDecoder.decode(xml, "UTF-8");
		fileName = URLDecoder.decode(fileName, "UTF-8");
		(new ExcelWriter()).generate(xml, fileName, resp);
	}

}