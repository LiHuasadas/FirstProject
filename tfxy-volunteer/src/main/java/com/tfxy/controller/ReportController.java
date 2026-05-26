package com.tfxy.controller;


import com.tfxy.query.ExportPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.result.Result;
import com.tfxy.service.ReportService;
import com.tfxy.vo.BusinessDataVO2;
import com.tfxy.vo.TurnoverReportVO;
import com.tfxy.vo.UserReportVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import javax.annotation.Resource;
import java.io.IOException;
import java.net.URLEncoder;
import java.time.LocalDate;

@Slf4j
@RestController
@RequiredArgsConstructor
@RequestMapping("/volunteer")
@Tag(name = "表格数据查看")
public class ReportController {

    private final ReportService reportService;

    //页面上半部分需要展示义工数据的统计，义工总数，日常义工和热门义工总数
    //页面下半部分需要分页展示义工数据。后面增加 详情按钮
    //根据需要查询的时间段，进行excel表格的数据导出
    /**
     * 功能 九
     * 导出运营数据报表
     * @param response
     */
    @GetMapping("/export")
    @Operation(summary = "导出 Excel运营数据报表")
    public void export(HttpServletResponse response,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
                       @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) throws IOException {
        // 设置响应内容类型为 Excel
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        // 设置字符编码
        response.setCharacterEncoding("UTF-8");
        // 设置文件名及下载方式（attachment 表示下载）
        String fileName = URLEncoder.encode("义工数据报表", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");
        reportService.exportBusinessData(response, begin, end);
    }
    @GetMapping("/exportPage")
    @Operation(summary = "分页展示数据报表")
    public Result<PageResult<BusinessDataVO2>> exportPage(ExportPageQuery exportPageQuery){
        return Result.success(reportService.exportPage(exportPageQuery));
    }

    //!实现数据展示
    /**
     * 根据时间范围查询义工运行数据
     * 查询已完成的义工数据
     */
    @Operation(summary = "根据时间范围查询义工运行数据")
    @GetMapping("/turnoverStatistics")
    public Result<TurnoverReportVO> turnoverStatistics(@DateTimeFormat(pattern = "yyyy-MM-dd")
                                                       LocalDate begin,
                                                       @DateTimeFormat(pattern = "yyyy-MM-dd")
                                                       LocalDate end) {
        return Result.success(reportService.turnoverStatistics(begin, end));
    }
    /**
     * 用户数据统计
     * @param begin
     * @param end
     * @return
     */
    @GetMapping("/userStatistics")
    @Operation(summary = "用户数据统计")
    public Result<UserReportVO> userStatistics(
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate begin,
            @DateTimeFormat(pattern = "yyyy-MM-dd") LocalDate end) {
        return Result.success(reportService.getUserStatistics(begin, end));

    }


}
