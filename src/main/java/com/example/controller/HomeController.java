package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    // 根路径，渲染 index.html
    @GetMapping("/")
    public String home() {
        return "index";
    }

    // 映射其他页面
    @GetMapping("/1")
    public String page1() {
        return "1";
    }

    @GetMapping("/introduce")
    public String introduce() {
        return "introduce";
    }

    @GetMapping("/time")
    public String time() {
        return "time";
    }

    @GetMapping("/training")
    public String training() {
        return "training";
    }

    @GetMapping("/li-shi-yan-ge")
    public String liShiYanGe() {
        return "历史沿革（也是概况首页）";
    }

    @GetMapping("/zi-xun-dong-tai")
    public String ziXunDongTai() {
        return "咨询动态";
    }

    @GetMapping("/zai-xian-liu-yan")
    public String zaiXianLiuYan() {
        return "在线留言";
    }

    @GetMapping("/jiao-yu-huo-dong")
    public String jiaoYuHuoDong() {
        return "教育活动";
    }

    @GetMapping("/wen-wu-zhan-lan")
    public String wenWuZhanLan(Model model) {
        return "文物展览查看更多"; // 对应 templates/文物展览.html
    }

    @GetMapping("/xuan-chuan-ying-xiang")
    public String xuanChuanYingXiang() {
        return "宣传影像";
    }

    @GetMapping("/dao-hang-ye")
    public String daoHangDiTu() {
        return "导航页";
    }

    @GetMapping("/zhen-yao-tong-zhi")
    public String benGuanGaiKuang() {
        return "政要通知";
    }

    @GetMapping("/zhen-yao-tong-zhi-xiang-qing")
    public String changDiWeiZhi() {
        return "政要通知详情";
    }

    @GetMapping("/wen-hua-yi-yi")
    public String lianXiFangShi() {
        return "文化意义";
    }

    @GetMapping("/wen-hua-yi-zhi")
    public String xiangQingYe2() {
        return "详情页2";
    }

    @GetMapping("/xiang-qing-ye-jun-hao")
    public String xiangQingYeJunHao() {
        return "详情页—军号";
    }

    @GetMapping("/xiang-qing-ye-shou-qiang")
    public String xiangQingYeShouQiang() {
        return "详情页—手枪";
    }

    @GetMapping("/jiao-huo")
    public String xiangQingYeHongJun() {
        return "详情页—缴获";
    }

    @GetMapping("/xiang-qing-ye-zheng-zhang")
    public String xiangQingYeZhengZhang() {
        return "详情页—证章";
    }

    @GetMapping("/zhong-yao-di-wei")
    public String zhongYaoDiWei() {
        return "重要地位";
    }

    @GetMapping("/lian-xi-fang-shi")
    public String lianxiwomen() {
        return "联系我们";
    }

    @GetMapping("/admin-panel")
    public String admin_Panel() {
        return "管理员登录";
    }
    @GetMapping("/admin-panel2")
    public String admin_Panel2() {
        return "admin-panel"; // 可能是一个不同的管理员面板
    }

    @GetMapping("/mylouyan")
    public String myLouYan() {
        return "我的留言";
    }

    @GetMapping("/register")
    public String regitser() {
        return "register";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
