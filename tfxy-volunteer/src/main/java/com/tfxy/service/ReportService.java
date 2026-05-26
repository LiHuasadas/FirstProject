package com.tfxy.service;

import com.tfxy.query.ExportPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.vo.BusinessDataVO2;
import com.tfxy.vo.TurnoverReportVO;
import com.tfxy.vo.UserReportVO;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.time.LocalDate;

public interface ReportService {
    void exportBusinessData(HttpServletResponse response, LocalDate begin, LocalDate end)throws IOException;

    TurnoverReportVO turnoverStatistics(LocalDate begin, LocalDate end);

    UserReportVO getUserStatistics(LocalDate begin, LocalDate end);

    PageResult<BusinessDataVO2> exportPage(ExportPageQuery exportPageQuery);
}
