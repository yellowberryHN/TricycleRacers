Function treeclusterclear%()
    Local local0.treecluster
    For local0 = Each treecluster
        clearsurface(local0\Field5, $01, $01)
        clearsurface(local0\Field7, $01, $01)
    Next
    Return $00
End Function
