package com.tfxy.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.tfxy.api.client.AdminClient;
import com.tfxy.enums.OrderStatus;
import com.tfxy.enums.VolunteerType;
import com.tfxy.query.ExportPageQuery;
import com.tfxy.result.PageResult;
import com.tfxy.service.IVolunteerService;
import com.tfxy.service.ReportService;
import com.tfxy.vo.BusinessDataVO;
import com.tfxy.vo.BusinessDataVO2;
import com.tfxy.vo.TurnoverReportVO;
import com.tfxy.vo.UserReportVO;
import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.io.InputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@RequiredArgsConstructor
@Service
public class ReportServiceImpl implements ReportService {

    private final AdminClient adminClient;
    private final IVolunteerService volunteerService;

    /**
     * 导出范围内的义工数据表
     * @param response
     */
    @Override
    public void exportBusinessData(HttpServletResponse response, LocalDate begin, LocalDate end) throws IOException {

        try {
            int j = 3;
            int i = 3;
            //将 begin 日期转换为当天的开始时间（00:00:00）
            LocalDateTime todayStart = begin.atStartOfDay();
            LocalDateTime todayEnd = end.atTime(23, 59, 59, 999_000_000);
            //提供Excel模板文件
            InputStream inputStream = this.getClass().getClassLoader().getResourceAsStream("template/volunteerData.xlsx");
            //基于提供好的模板文件创建一个新的Excel对象
            assert inputStream != null;
            XSSFWorkbook excel = new XSSFWorkbook(inputStream);
            //获得Excel文件中的一个Sheet页
            XSSFSheet sheet = excel.getSheet("Sheet1");
            //获取第2行
            XSSFRow dateRow = sheet.getRow(1);
            if (dateRow == null) {
                dateRow = sheet.createRow(1);
            }
            XSSFCell dateCell = dateRow.getCell(1);
            if (dateCell == null) {
                dateCell = dateRow.createCell(1);
            }
            // 定义格式化器，指定格式为 yyyy-MM-dd HH:mm
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            dateCell.setCellValue(todayStart.format(formatter) + "至" + todayEnd.format(formatter));

            //查询Volunteer表，把数据封装成一个list集合
            //BusinessDataVO2 数据集合，也是volunteer数据集合
            List<BusinessDataVO2> orderAndStudent = new ArrayList<>();
            //（需要的义工数据）
            List<BusinessDataVO> volunteer = volunteerService.queryAllVolunteerByTime(todayStart, todayEnd);

            List<Long> createIds = volunteer.stream()
                    .map(BusinessDataVO::getCreateUser)
                    .collect(Collectors.toList());
            /**
             * volunteer表数据，已经查询好，并且封装到BusinessDataVO中了
             */
            Map<Long, String> createName =adminClient.getBatchNameById(createIds);
            // 4. 赋值
            volunteer.forEach(vo -> {
                String creatorName = createName.get(vo.getCreateUser());
                vo.setCreateName(creatorName != null ? creatorName : "管理员");
            });

            //2.根据id 查询volunteer_order表
            List<Long> VolunteerIds = volunteer.stream()
                    .map(BusinessDataVO::getId)
                    .filter(Objects::nonNull)
                    .distinct()
                    .collect(Collectors.toList());

            List<BusinessDataVO2> volunteerOrderService = volunteerService.queryAllOrderById(VolunteerIds);

            // 使用 List<Map> 处理多对一关系
            Map<Long, List<BusinessDataVO2>> volunteerIdListMap = new HashMap<>();
            for (BusinessDataVO2 businessDataVO2 : volunteerOrderService) {
                volunteerIdListMap.computeIfAbsent(businessDataVO2.getVolunteerId(), k -> new ArrayList<>())
                        .add(businessDataVO2);
            }
            // 遍历 volunteer 列表
            for (BusinessDataVO businessDataVO : volunteer) {
                List<BusinessDataVO2> targets = volunteerIdListMap.get(businessDataVO.getId());
                if (targets != null && !targets.isEmpty()) {
                    // 处理所有匹配的记录
                    for (BusinessDataVO2 target : targets) {
                        target.setTitle(businessDataVO.getTitle());
                        target.setType(businessDataVO.getType());
                        target.setCreateUser(businessDataVO.getCreateUser());
                        target.setCreateName(businessDataVO.getCreateName());
                        target.setCreateTime(businessDataVO.getCreateTime());
                    }
                }
            }

//            for(BusinessDataVO businessDataVO : volunteer){
//                for (BusinessDataVO2 businessDataVO2 : volunteerOrderService) {
//                   if(businessDataVO.getId().equals(businessDataVO2.getVolunteerId())){
//                       businessDataVO2.setTitle(businessDataVO.getTitle());
//                       businessDataVO2.setType(businessDataVO.getType());
//                       businessDataVO2.setCreateUser(businessDataVO.getCreateUser());
//                       businessDataVO2.setCreateName(businessDataVO.getCreateName());
//                       businessDataVO2.setCreateTime(businessDataVO.getCreateTime());
//                   }
//                }
//            }

            for(BusinessDataVO2 businessDataVO : volunteerOrderService){
                //获取第4行
                //从第第4行开始插入数据 i = 3
                XSSFRow row = sheet.getRow(i);

                XSSFCell cell00 = row.getCell(0);
                if (cell00 == null) {
                    cell00 = row.createCell(0);
                }
                cell00.setCellValue(businessDataVO.getCreateUser());//创建人id

                XSSFCell cell1a = row.getCell(1);
                if (cell1a == null) {
                    cell1a = row.createCell(1);
                }
                cell1a.setCellValue(businessDataVO.getCreateName());//创建人

                XSSFCell cell22 = row.getCell(2);
                if (cell22 == null) {
                    cell22 = row.createCell(2);
                }
                cell22.setCellValue((businessDataVO.getCreateTime()).format(formatter));//创建时间

                XSSFCell cell44 = row.getCell(3);
                if (cell44 == null) {
                    cell44 = row.createCell(3);
                }
                cell44.setCellValue(businessDataVO.getTitle());//义工标题

                XSSFCell cell55 = row.getCell(4);
                if (cell55 == null) {
                    cell55 = row.createCell(4);
                }
                cell55.setCellValue(String.valueOf(businessDataVO.getType()));//义工类型

                // 检查并创建单元格（6-19列）
                XSSFCell cell6 = row.getCell(5);
                if (cell6 == null) cell6 = row.createCell(5);
                cell6.setCellValue(businessDataVO.getStatus());//义工状态

                XSSFCell cell7 = row.getCell(6);
                if (cell7 == null) cell7 = row.createCell(6);
                cell7.setCellValue((businessDataVO.getCreateOrder()).format(formatter));//下单时间

                XSSFCell cell8 = row.getCell(7);
                if (cell8 == null) cell8 = row.createCell(7);
                if(businessDataVO.getUseTime() != null) {
                    cell8.setCellValue((businessDataVO.getUseTime()).format(formatter));//核销时间
                }else{
                    cell8.setCellValue("");
                }

                XSSFCell cell9 = row.getCell(8);
                if (cell9 == null) cell9 = row.createCell(8);
                if (businessDataVO.getRefundTime() != null) {
                    cell9.setCellValue((businessDataVO.getRefundTime()).format(formatter));//取消时间
                }else {
                    cell9.setCellValue("");
                }

                XSSFCell cell10 = row.getCell(9);
                if (cell10 == null) cell10 = row.createCell(9);
                cell10.setCellValue(businessDataVO.getUserId());//学生id

                XSSFCell cell11 = row.getCell(10);
                if (cell11 == null) cell11 = row.createCell(10);
                cell11.setCellValue(businessDataVO.getName());//学生姓名

                XSSFCell cell12 = row.getCell(11);
                if (cell12 == null) cell12 = row.createCell(11);
                cell12.setCellValue(businessDataVO.getSex());//学生性别

                XSSFCell cell13 = row.getCell(12);
                if (cell13 == null) cell13 = row.createCell(12);
                cell13.setCellValue(businessDataVO.getIdNumber());//学生学号

                XSSFCell cell14 = row.getCell(13);
                if (cell14 == null) cell14 = row.createCell(13);
                cell14.setCellValue(businessDataVO.getCampus());//学生所在校区

                XSSFCell cell15 = row.getCell(14);
                if (cell15 == null) cell15 = row.createCell(14);
                cell15.setCellValue(businessDataVO.getCollege());//学生所在学院

                XSSFCell cell16 = row.getCell(15);
                if (cell16 == null) cell16 = row.createCell(15);
                cell16.setCellValue(businessDataVO.getCounselor());//辅导员名称

                XSSFCell cell17 = row.getCell(16);
                if (cell17 == null) cell17 = row.createCell(16);
                cell17.setCellValue(businessDataVO.getEducation());//学历层次

                //XSSFCell cell19 = row1.getCell(17);
                //if (cell19 == null) cell19 = row1.createCell(17);
                //cell19.setCellValue(businessDataVO2.getGrade()); //学生年级

                XSSFCell cell18 = row.getCell(17);
                if (cell18 == null) cell18 = row.createCell(17);
                cell18.setCellValue(businessDataVO.getClassName());//学生所在班级

                i++;
            }

            //通过输出流将 文件下载到客户端浏览器中
            ServletOutputStream out = response.getOutputStream();
            excel.write(out);
            //关闭资源
            out.flush();
            out.close();
            excel.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    /**
     * 义工相关数据统计
     * @param begin
     * @param end
     * @return
     */
    @Override
    public TurnoverReportVO turnoverStatistics(LocalDate begin, LocalDate end) {
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);
        while (!begin.equals(end)) {
            begin = begin.plusDays(1);
            dateList.add(begin);
        }
        List<Double> turnoverList = new ArrayList<>();
        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            Map map = new HashMap();
            map.put("status", OrderStatus.COMPLETE);
            map.put("begin",beginTime);
            map.put("end", endTime);
            Double turnover =  volunteerService.sumByMap(map);
            turnover = turnover == null ? 0.0 : turnover;
            turnoverList.add(turnover);
        }
        //数据封装
        return TurnoverReportVO.builder()
                .dateList(StringUtils.join(dateList,","))
                .turnoverList(StringUtils.join(turnoverList,","))
                .build();
    }

    /**
     * 根据时间区间统计用户数量
     * @return
     */
    @Override
    public UserReportVO getUserStatistics(LocalDate begin, LocalDate end) {
        List<LocalDate> dateList = new ArrayList<>();
        dateList.add(begin);

        while (!begin.equals(end)){
            begin = begin.plusDays(1);
            dateList.add(begin);
        }
        List<Integer> newUserList = new ArrayList<>(); //新增用户数
        List<Integer> totalUserList = new ArrayList<>(); //总用户数

        for (LocalDate date : dateList) {
            LocalDateTime beginTime = LocalDateTime.of(date, LocalTime.MIN);
            LocalDateTime endTime = LocalDateTime.of(date, LocalTime.MAX);
            //新增用户数量 select count(id) from user where create_time > ? and create_time < ?
            Integer newUser = getUserCount(beginTime, endTime);
            //总用户数量 select count(id) from user where  create_time < ?
            Integer totalUser = getUserCount(null, endTime);

            newUserList.add(newUser);
            totalUserList.add(totalUser);
        }

        return UserReportVO.builder()
                .dateList(StringUtils.join(dateList,","))
                .newUserList(StringUtils.join(newUserList,","))
                .totalUserList(StringUtils.join(totalUserList,","))
                .build();
    }

    @Override
    public PageResult<BusinessDataVO2> exportPage(ExportPageQuery exportPageQuery) {

        // 查询Volunteer表，把数据封装成一个list集合
        PageResult<BusinessDataVO> page = volunteerService.exportPage(exportPageQuery);
        List<BusinessDataVO> volunteer = page.getList();

        List<Long> createIds = volunteer.stream()
                .map(BusinessDataVO::getCreateUser)
                .collect(Collectors.toList());

        // volunteer表数据，已经查询好，并且封装到BusinessDataVO中了
        Map<Long, String> createName = adminClient.getBatchNameById(createIds);

        // 设置创建人名称
        volunteer.forEach(vo -> {
            String creatorName = createName.get(vo.getCreateUser());
            vo.setCreateName(creatorName != null ? creatorName : "管理员");
        });

        // 根据id 查询volunteer_order表
        List<Long> VolunteerIds = volunteer.stream()
                .map(BusinessDataVO::getId)
                .filter(Objects::nonNull)
                .distinct()
                .collect(Collectors.toList());
        List<BusinessDataVO2> volunteerOrderService = volunteerService.queryAllOrderById(VolunteerIds);

        // 使用 Map 处理一对多关系
        Map<Long, List<BusinessDataVO2>> volunteerIdListMap = new HashMap<>();
        for (BusinessDataVO2 businessDataVO2 : volunteerOrderService) {
            volunteerIdListMap.computeIfAbsent(businessDataVO2.getVolunteerId(), k -> new ArrayList<>())
                    .add(businessDataVO2);
        }

        // 关联volunteer和volunteer_order数据
        for (BusinessDataVO businessDataVO : volunteer) {
            List<BusinessDataVO2> targets = volunteerIdListMap.get(businessDataVO.getId());
            if (targets != null && !targets.isEmpty()) {
                for (BusinessDataVO2 target : targets) {
                    target.setTitle(businessDataVO.getTitle());
                    target.setType(businessDataVO.getType());
                    target.setCreateUser(businessDataVO.getCreateUser());
                    target.setCreateName(businessDataVO.getCreateName());
                    target.setCreateTime(businessDataVO.getCreateTime());
                }
            }
        }
        // 分页处理
        int total = volunteerOrderService.size();
        Long pageSize = exportPageQuery.getPageSize();
        Long pageNo = exportPageQuery.getPageNo();
        // 计算总页数
        long pages = (total + pageSize - 1) / pageSize; // 向上取整计算总页数

        // 计算当前页的数据
        int fromIndex = (int) ((pageNo - 1) * pageSize);
        int toIndex = Math.min(fromIndex + pageSize.intValue(), total);
        List<BusinessDataVO2> pagedData = new ArrayList<>();
        if (fromIndex < total) {
            pagedData = volunteerOrderService.subList(fromIndex, toIndex);
        }
        // 返回分页结果，注意参数顺序：total, pages, list
        return new PageResult<>((long) total, pages, pagedData);

    }

    private Integer getUserCount(LocalDateTime beginTime, LocalDateTime endTime) {
        Map map = new HashMap();
        map.put("begin",beginTime);
        map.put("end", endTime);
        return volunteerService.countByMap(map);
    }
}
