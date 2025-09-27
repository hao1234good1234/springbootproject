package com.happy.controller;

import com.happy.common.Result;
import com.happy.dto.UserDTO;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/user")
public class UserController {
    // 创建一个logger实例，通常以当前类作为参数
    private static final Logger logger = LoggerFactory.getLogger(UserController.class);

    /**
     * 简单封装类的参数校验
     * @param name
     * @param age
     * @return
     */
    @RequestMapping("/addOne")
    public Result<?> addOne(@NotBlank(message = "用户名不能为空") String name, @NotNull(message = "年龄不能为空") Integer age) {
        // 记录调试信息
        logger.debug("用户名：{}，年龄：{}", name, age);
        try {
            // 模拟业务逻辑
//            int i = 10 / 0;
            // 记录信息级别日志
            logger.info("添加用户成功! 用户名：{}，年龄：{}", name, age);
        } catch (Exception e) {
            // 记录错误级别日志
            logger.error("添加用户失败", e);
            return new Result<>(400, "添加用户失败");
        }
        return new Result<>(200, "添加成功");
    }

    /**
     * 自定义类的参数校验
     * @param user
     * @return
     */
    @RequestMapping("/addUser")
    public Result<?> addUser(@Validated UserDTO user) {
        return new Result<>(200, "添加成功");

    }

    /**
     * json对象的参数校验
     * @param user
     * @return
     */
    @RequestMapping("/addUser2")
    public Result<?> addUser2(@RequestBody @Validated UserDTO user) {
        return new Result<>(200, "添加成功");

    }
}
