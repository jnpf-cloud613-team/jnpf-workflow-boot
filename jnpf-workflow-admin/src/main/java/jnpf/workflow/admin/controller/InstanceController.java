package jnpf.workflow.admin.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jnpf.workflow.admin.result.Result;
import jnpf.workflow.common.exception.ResultCode;
import jnpf.workflow.common.model.fo.InstanceDeleteFo;
import jnpf.workflow.common.model.fo.InstanceStartFo;
import jnpf.workflow.common.model.vo.HistoricInstanceVo;
import jnpf.workflow.common.model.vo.InstanceVo;
import jnpf.workflow.common.service.IInstanceService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

/**
 * 流程实例控制层
 *
 * @author JNPF Flowable@YinMai Info. Co., Ltd
 * @version 1.0.0
 * @since 2024/4/7 16:29
 */
@Slf4j
@Tag(name = "流程实例控制层", description = "InstanceController")
@RestController
@RequestMapping("/api/Flow/instance")
@RequiredArgsConstructor
public class InstanceController {
    private final IInstanceService instanceService;

    /**
     * 启动流程实例
     *
     * @param fo {@link InstanceStartFo}
     * @return {@link Result<InstanceVo>}
     * @since 2024/4/7 17:35
     **/
    @Operation(summary = "start", description = "启动流程实例")
    @PostMapping("/start")
    public Result<InstanceVo> start(@RequestBody @Valid InstanceStartFo fo) {
        InstanceVo vo = instanceService.startById(fo);
        if (null != vo) {
            return Result.success(vo);
        }
        return Result.failed(ResultCode.START_FAILURE);
    }

    /**
     * 获取流程实例
     *
     * @param instanceId {@link String}
     * @return {@link Result<HistoricInstanceVo>}
     * @since 2024/4/7 18:17
     **/
    @Operation(summary = "get", description = "获取流程实例")
    @GetMapping("/{instanceId}")
    public Result<HistoricInstanceVo> getInstance(@PathVariable("instanceId") String instanceId) {
        return Result.success(instanceService.getHistoricProcessInstance(instanceId));
    }

    /**
     * 删除流程实例
     *
     * @param fo {@link InstanceDeleteFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/7 17:35
     **/
    @Operation(summary = "delete", description = "删除流程实例")
    @DeleteMapping
    public Result<Boolean> delete(InstanceDeleteFo fo) {
        if (instanceService.deleteInstance(fo)) {
            return Result.success(ResultCode.DELETE_SUCCESS);
        }
        return Result.failed(ResultCode.DELETE_FAILURE);
    }
}
