Function treeaddverts%(arg0%, arg1%, arg2%, arg3%)
    Local local0#
    Local local1#
    Local local2#
    Local local3#
    Local local4#
    Local local5#
    Local local6#
    Local local7#
    Local local8#
    Local local9#
    Local local10#
    Local local11%
    Local local12%
    treeaddvertvcoord = ($02 - treeaddvertvcoord)
    local0 = (Float treeaddvertvcoord)
    local1 = 1.0
    tformpoint(-0.5, 0.0, -0.5, arg2, arg0)
    local2 = tformedx()
    local3 = tformedy()
    local4 = tformedz()
    tformpoint(0.0, 0.0, 0.5, arg2, arg0)
    local5 = tformedx()
    local6 = tformedy()
    local7 = tformedz()
    tformpoint(0.5, 0.0, -0.5, arg2, arg0)
    local8 = tformedx()
    local9 = tformedy()
    local10 = tformedz()
    local11 = addvertex(arg1, local2, local3, local4, 0.0, local0, 1.0)
    addvertex(arg1, local5, local6, local7, local1, local0, 1.0)
    addvertex(arg1, local5, local6, local7, 0.0, local0, 1.0)
    addvertex(arg1, local8, local9, local10, local1, local0, 1.0)
    addvertex(arg1, local8, local9, local10, 0.0, local0, 1.0)
    addvertex(arg1, local2, local3, local4, local1, local0, 1.0)
    If (arg3 <> $FFFFFFFF) Then
        local12 = (local11 - $06)
        addtriangle(arg1, (local12 + $00), (local12 + $06), (local12 + $07))
        addtriangle(arg1, (local12 + $00), (local12 + $07), (local12 + $01))
        addtriangle(arg1, (local12 + $02), (local12 + $08), (local12 + $09))
        addtriangle(arg1, (local12 + $02), (local12 + $09), (local12 + $03))
        addtriangle(arg1, (local12 + $04), (local12 + $0A), (local12 + $0B))
        addtriangle(arg1, (local12 + $04), (local12 + $0B), (local12 + $05))
        addtriangle(arg1, (local12 + $07), (local12 + $06), (local12 + $00))
        addtriangle(arg1, (local12 + $01), (local12 + $07), (local12 + $00))
        addtriangle(arg1, (local12 + $09), (local12 + $08), (local12 + $02))
        addtriangle(arg1, (local12 + $03), (local12 + $09), (local12 + $02))
        addtriangle(arg1, (local12 + $0B), (local12 + $0A), (local12 + $04))
        addtriangle(arg1, (local12 + $05), (local12 + $0B), (local12 + $04))
    EndIf
    Return local11
    Return $00
End Function
