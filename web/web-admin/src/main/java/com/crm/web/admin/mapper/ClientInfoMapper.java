package com.crm.web.admin.mapper;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.crm.model.entity.ClientInfo;
import com.crm.web.admin.vo.client.ClientDetailVo;
import com.crm.web.admin.vo.client.ClientListVo;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface ClientInfoMapper extends BaseMapper<ClientInfo> {

    /**
     * 自定义分页查询，MyBatis-Plus 会基于 Page 自动进行 count，并注入 total/current/size
     */
    List<ClientListVo> selectPageVo(
            Page<ClientListVo> page,
            @Param("name") String name,
            @Param("phone") String phone,
            @Param("businessType") String businessType,
            @Param("progressStatus") String progressStatus,
            @Param("sourceChannel") String sourceChannel,
            @Param("staffId") Long staffId,
            @Param("createdFrom") LocalDateTime createdFrom,
            @Param("createdTo") LocalDateTime createdTo,
            @Param("includeDeleted") boolean includeDeleted
    );

    ClientDetailVo selectDetailVoById(@Param("id") Long id);



    int updateByIdWithLock(@Param("e") ClientInfo e,
                           @Param("oldUpdateTime") LocalDateTime oldUpdateTime);


}
