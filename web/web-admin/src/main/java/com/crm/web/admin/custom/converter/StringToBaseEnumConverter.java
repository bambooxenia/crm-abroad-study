package com.crm.web.admin.custom.converter;

import com.crm.model.enums.BaseEnum;
import org.springframework.core.convert.converter.Converter;
import org.springframework.core.convert.converter.ConverterFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.Arrays;
import java.util.stream.Collectors;

@Component
public class StringToBaseEnumConverter implements ConverterFactory<String, BaseEnum> {

    @Override
    @SuppressWarnings("unchecked")
    public <T extends BaseEnum> Converter<String, T> getConverter(Class<T> targetType) {
        return source -> convert(source, targetType);
    }

    private <T extends BaseEnum> T convert(String source, Class<T> targetType) {
        // 1) 处理空值：空串或全空白 → 返回 null（适合可选查询参数）
        if (!StringUtils.hasText(source)) {
            return null;
        }
        final String trimmed = source.trim();

        // 2) 优先尝试按 code（int）匹配
        Integer code = tryParseInt(trimmed);
        if (code != null) {
            for (T e : targetType.getEnumConstants()) {
                if (e.getCode() == code) {
                    return e;
                }
            }
        }

        // 3) 兜底：按枚举名匹配（不区分大小写），方便像 ?status=SIGNED 这种写法
        for (T e : targetType.getEnumConstants()) {
            if (e instanceof Enum<?> en && en.name().equalsIgnoreCase(trimmed)) {
                return e;
            }
        }

        // 4) 全部不匹配 → 抛出友好错误，列出允许值
        String allowed = Arrays.stream(targetType.getEnumConstants())
                .map(e -> {
                    String name = (e instanceof Enum<?> en) ? en.name() : "?";
                    return name + "(" + e.getCode() + ")";
                })
                .collect(Collectors.joining(", "));

        throw new IllegalArgumentException(
                "无法将参数\"" + source + "\"转换为 " + targetType.getSimpleName() +
                        "。可用取值: " + allowed + "（支持 code 或枚举名）");
    }

    private Integer tryParseInt(String s) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException ignore) {
            return null;
        }
    }
}
