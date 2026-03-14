package jnpf.workflow.admin.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jnpf.workflow.admin.result.Result;
import jnpf.workflow.common.exception.ResultCode;
import jnpf.workflow.common.model.fo.DefinitionDeleteFo;
import jnpf.workflow.common.model.fo.DefinitionDeployFo;
import jnpf.workflow.common.model.vo.DefinitionVo;
import jnpf.workflow.common.model.vo.DeploymentVo;
import jnpf.workflow.common.service.IDefinitionService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 流程定义控制层
 *
 * @author JNPF Flowable@YinMai Info. Co., Ltd
 * @version 1.0.0
 * @since 2024/4/7 10:36
 */
@Slf4j
@Tag(name = "流程定义控制层", description = "DefinitionController")
@RestController
@RequestMapping("/api/Flow/definition")
@RequiredArgsConstructor
public class DefinitionController {
    private final IDefinitionService definitionService;

    /**
     * 部署流程定义
     *
     * @param fo {@link DefinitionDeployFo}
     * @return {@link Result<DeploymentVo>}
     * @since 2024/4/7 13:39
     **/
    @Operation(summary = "deploy", description = "部署流程定义")
    @PostMapping("/deploy")
    public Result<DeploymentVo> deploy(@RequestBody @Valid DefinitionDeployFo fo) {
        DeploymentVo vo = definitionService.deployDefinition(fo);
        if (null != vo) {
            return Result.success(vo);
        }
        return Result.failed(ResultCode.DEPLOY_FAILURE);
    }

    /**
     * 列表查询流程定义
     *
     * @return {@link Result<List<DefinitionVo>>}
     * @since 2024/4/7 13:39
     **/
    @Operation(summary = "list", description = "列表查询流程定义")
    @GetMapping("/list")
    public Result<List<DefinitionVo>> list() {
        return Result.success(definitionService.listDefinition());
    }

    /**
     * 删除流程定义
     *
     * @param fo {@link DefinitionDeleteFo}
     * @return {@link Result<Boolean>}
     * @since 2024/4/7 13:39
     **/
    @Operation(summary = "delete", description = "删除流程定义")
    @DeleteMapping
    public Result<Boolean> delete(@Valid DefinitionDeleteFo fo) {
        if (definitionService.deleteDefinition(fo)) {
            return Result.success(ResultCode.DELETE_SUCCESS);
        }
        return Result.failed(ResultCode.DELETE_FAILURE);
    }

    /**
     * 获取流程元素
     *
     * @param deploymentId 部署ID
     */
    @Operation(summary = "get", description = "获取流程元素")
    @GetMapping("/{deploymentId}")
    public Result getStructure(@PathVariable("deploymentId") String deploymentId) {
        return Result.success(definitionService.getStructure(deploymentId));
    }
}
