Function treeclusterupdate%()
    Local local0.treecluster
    For local0 = Each treecluster
        updatenormals(local0\Field4)
        updatenormals(local0\Field6)
    Next
    Return $00
End Function
