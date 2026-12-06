package pt.alinha.__PKG__.internal.web

import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

/**
 * The plugin's HTTP endpoints, under `/api/__ID__`. Each one needs `@RequiresPermission(resource, action)`
 * (RNF07/08) and a path in the main repo's `contracts/openapi/alinha.yaml`.
 */
@RestController
@RequestMapping("/api/__ID__")
class __CLASS__Controller
