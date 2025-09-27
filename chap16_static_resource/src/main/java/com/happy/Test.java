package com.happy;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.dataformat.yaml.YAMLFactory;
import com.fasterxml.jackson.dataformat.yaml.YAMLGenerator;
import com.happy.entity.User;

public class Test {
    public static void main(String[] args) throws JsonProcessingException {
            // 独立测试：不依赖 Spring
            YAMLFactory factory = YAMLFactory.builder()
                    .disable(YAMLGenerator.Feature.WRITE_DOC_START_MARKER)
                    .build();

            ObjectMapper mapper = new ObjectMapper(factory);

            User user = new User();
            user.setName("Test");
            user.setAge(10);

            String yaml = mapper.writeValueAsString(user);
            System.out.println("=== 输出 YAML ===");
            System.out.println(yaml);
        }
}
