Function treeclear%()
    Local local0.treecluster
    Local local1%
    For local0 = Each treecluster
        treeclusterdelete(local0, $00)
    Next
    For local1 = $00 To $0A Step $01
        If (treetexture(local1) <> $00) Then
            freetexture(treetexture(local1))
            treetexture(local1) = $00
        EndIf
        If (treeleaftexture(local1) <> $00) Then
            freetexture(treeleaftexture(local1))
            treeleaftexture(local1) = $00
        EndIf
    Next
    Delete Each tree
    Return $00
End Function
