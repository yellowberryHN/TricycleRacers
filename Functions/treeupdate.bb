Function treeupdate%()
    Local local0.tree
    Local local1.treecluster
    treeclusterclear()
    For local0 = Each tree
        local1 = treeclusterfind(local0\Field0, local0\Field1, local0\Field2, local0\Field3)
        If (local1 <> Null) Then
            seedrnd(local0\Field4)
            treegenerate(local0\Field1, local0\Field2, local0\Field3, local1, local0\Field5, local0\Field6, local0\Field7, local0\Field8, local0\Field9, local0\Field10, local0\Field11, local0\Field12, local0\Field13)
        EndIf
    Next
    treeclusterupdate()
    Return $00
End Function
