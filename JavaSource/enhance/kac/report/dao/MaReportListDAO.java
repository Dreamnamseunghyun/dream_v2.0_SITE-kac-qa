package enhance.kac.report.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.report.dto.MaReportListDTO;

public interface MaReportListDAO
{
    public List findList(MaReportListDTO maReportListDTO, User user);
    public String findTotalCount(MaReportListDTO maReportListDTO, User user);
}
