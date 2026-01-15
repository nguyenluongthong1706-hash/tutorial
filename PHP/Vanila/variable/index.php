<?= 9 + 2?>
<?php
$__car = "hyndai";
$__number = 21;
$__cost = 3000.2 ;
$__currency = "USD";
ECHO ($__car . " has " . $__number . " and each thing has " . $__cost . " " . $__currency);
$title1 = "What is the php?";
$content1 = "PHP (Hypertext Preprocessor) is the script programming on the serve-side.";
$title2 = "PHP's characteristics";
$content2 = "It was developed from C language so Its syntax is same C language";
$content3 = "In the PHP, the end of the statement is the semicolon(;)";
$content4 = "PHP script can be replaced anywhere on the document. It can be scriptlet in the HTML, JS so A PHP file can contain language (HTML, JS)";
$content5 = "PHP is the loosely typed language, It automationly associates data type to the variable base on its value. That mean that if We add a string to an interger, It will not be error which It will become a string.";
$content6 = "Variable in php distinguish the difference between lower case and upper case, the opposite built-in funtion, user-defined function, class, and (if, else, which, echo) syntax are not case-sensitive";
$variable = "variable";
$vaRiabLe = "vaRiabLe";
?> 
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Intro PHP</title>
</head>
<body>
    <div class="container">
        <div class="header" style="text-align:center;border-bottom:1px solid gray; margin: 6px 0;">
            PHP intro
        </div>
        <div class="body">
            <div class="item" style="margin-bottom:3px; padding:3px 0">
                <h1><?=$title1?></h1>
                <p><?=$content1?></p>
            <div>
            <div class="item" style="margin-bottom:3px; padding:3px 0">
                <h1><?=$title2?></h1>
                <ul>
                    <li><?=$content2?></li>
                    <li><?=$content3?></li>
                    <li><?=$content4?></li>
                    <li><?=$content5?></li>
                    <li><?=$content6?></li>
                </ul>
            <div>
            <p>
        </div>
        <div class="footer"style="text-align:center;border-top:1px solid gray; margin: 6px 0;">

        </div>
    </div>
</body>
</html>
{if $userGroupInfo.id == 'Employer'}
    <div class="col-xs-12 form-group">
        {search property="FullName" template="string.like.tpl"}
    </div>
{/if}
{if $userGroupInfo.id == 'Agency'}
    <div class="col-xs-12 form-group">
        {search property="AgencyName" template="string.like.tpl"}
    </div>
{/if}
<div class="col-xs-12 form-group">
    {search property="username" template="string.like.tpl"}
</div>
