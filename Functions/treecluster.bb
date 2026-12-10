Function treecluster.treecluster(arg0%, arg1#, arg2#, arg3#)
    Local local0.treecluster
    Local local1%
    local0 = (New treecluster)
    local0\Field0 = arg0
    local0\Field1 = arg1
    local0\Field2 = arg2
    local0\Field3 = arg3
    local0\Field4 = createmesh($00)
    local0\Field5 = createsurface(local0\Field4, $00)
    If (treetexture(local0\Field0) <> $00) Then
        entitytexture(local0\Field4, treetexture(local0\Field0), $00, $00)
    EndIf
    local0\Field6 = createmesh($00)
    local0\Field7 = createsurface(local0\Field6, $00)
    entityfx(local0\Field6, $01)
    entitycolor(local0\Field6, 0.0, 150.0, 0.0)
    local1 = local0\Field0
    If (local1 = $03) Then
        entitycolor(local0\Field6, 180.0, 0.0, 0.0)
    EndIf
    positionentity(local0\Field4, local0\Field1, local0\Field2, local0\Field3, $00)
    positionentity(local0\Field6, local0\Field1, local0\Field2, local0\Field3, $00)
    If (treeleaftexture(local0\Field0) <> $00) Then
        entitytexture(local0\Field6, treeleaftexture(local0\Field0), $00, $00)
    EndIf
    treeupdate()
    Return local0
    Return Null
End Function
