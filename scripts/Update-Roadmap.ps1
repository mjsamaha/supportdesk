param(
  [Parameter(Mandatory)][string]$Csv,
  [string]$Out = "docs/ROADMAP.md"
)

$issues = Import-Csv $Csv -Encoding UTF8 |
  Sort-Object { [int]($_.ID -replace '\D','') }

$done  = @($issues | Where-Object Status -eq 'Done').Count
$total = @($issues).Count

$lines = @(
  "# Roadmap", "",
  "Snapshot of the Linear board as of $(Get-Date -Format 'yyyy-MM-dd'): **$done of $total issues done.**", ""
)

$projects = $issues | Group-Object Project
foreach ($proj in $projects) {
  $lines += "## $($proj.Name)", ""
  $milestones = $proj.Group | Group-Object 'Project Milestone'
  foreach ($ms in $milestones) {
    $msDone = @($ms.Group | Where-Object Status -eq 'Done').Count
    $lines += "### $($ms.Name) ($msDone/$($ms.Count))", ""
    $lines += "| Issue | Title | Status |", "|---|---|---|"
    foreach ($i in $ms.Group) {
      $lines += "| $($i.ID) | $($i.Title) | $($i.Status) |"
    }
    $lines += ""
  }
}

New-Item -ItemType Directory -Force (Split-Path $Out) | Out-Null
$lines | Set-Content $Out -Encoding UTF8