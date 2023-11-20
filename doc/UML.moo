<?xml version="1.0" encoding="UTF-8"?>
<?PowerDesigner AppLocale="UTF16" ID="{C1DE4939-06A1-4418-9A30-EBCB55703DAB}" Label="" LastModificationDate="1699547011" Name="UML" Objects="121" Symbols="44" Target="Java" TargetLink="Reference" Type="{18112060-1A4B-11D1-83D9-444553540000}" signature="CLD_OBJECT_MODEL" version="15.0.0.2613"?>
<!-- Veuillez ne pas modifier ce fichier -->

<Model xmlns:a="attribute" xmlns:c="collection" xmlns:o="object">

<o:RootObject Id="o1">
<c:Children>
<o:Model Id="o2">
<a:ObjectID>C1DE4939-06A1-4418-9A30-EBCB55703DAB</a:ObjectID>
<a:Name>UML</a:Name>
<a:Code>UML</a:Code>
<a:CreationDate>1699542991</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699547011</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:PackageOptionsText>[FolderOptions]

[FolderOptions\Class Diagram Objects]
GenerationCheckModel=Yes
GenerationPath=
GenerationOptions=
GenerationTasks=
GenerationTargets=
GenerationSelections=</a:PackageOptionsText>
<a:ModelOptionsText>[ModelOptions]

[ModelOptions\Cld]
CaseSensitive=Yes
DisplayName=Yes
EnableTrans=Yes
EnableRequirements=No
ShowClss=No
DeftAttr=int
DeftMthd=int
DeftParm=int
DeftCont=java.util.Collection
DomnDttp=Yes
DomnChck=No
DomnRule=No
SupportDelay=No
PreviewEditable=Yes
AutoRealize=No
DttpFullName=Yes
DeftClssAttrVisi=private
VBNetPreprocessingSymbols=
CSharpPreprocessingSymbols=

[ModelOptions\Cld\NamingOptionsTemplates]

[ModelOptions\Cld\ClssNamingOptions]

[ModelOptions\Cld\ClssNamingOptions\CLDPCKG]

[ModelOptions\Cld\ClssNamingOptions\CLDPCKG\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,firstLowerWord)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDPCKG\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDDOMN]

[ModelOptions\Cld\ClssNamingOptions\CLDDOMN\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDDOMN\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDCLASS]

[ModelOptions\Cld\ClssNamingOptions\CLDCLASS\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,FirstUpperChar)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDCLASS\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDINTF]

[ModelOptions\Cld\ClssNamingOptions\CLDINTF\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,FirstUpperChar)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDINTF\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\UCDACTR]

[ModelOptions\Cld\ClssNamingOptions\UCDACTR\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\UCDACTR\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\UCDUCAS]

[ModelOptions\Cld\ClssNamingOptions\UCDUCAS\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\UCDUCAS\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\SQDOBJT]

[ModelOptions\Cld\ClssNamingOptions\SQDOBJT\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\SQDOBJT\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\SQDMSSG]

[ModelOptions\Cld\ClssNamingOptions\SQDMSSG\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\SQDMSSG\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CPDCOMP]

[ModelOptions\Cld\ClssNamingOptions\CPDCOMP\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,FirstUpperChar)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CPDCOMP\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDATTR]

[ModelOptions\Cld\ClssNamingOptions\CLDATTR\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,firstLowerWord)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDATTR\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDMETHOD]

[ModelOptions\Cld\ClssNamingOptions\CLDMETHOD\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,firstLowerWord)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDMETHOD\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDPARM]

[ModelOptions\Cld\ClssNamingOptions\CLDPARM\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,firstLowerWord)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDPARM\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMPORT]

[ModelOptions\Cld\ClssNamingOptions\OOMPORT\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMPORT\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMPART]

[ModelOptions\Cld\ClssNamingOptions\OOMPART\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMPART\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDASSC]

[ModelOptions\Cld\ClssNamingOptions\CLDASSC\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,,,firstLowerWord)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\CLDASSC\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\UCDASSC]

[ModelOptions\Cld\ClssNamingOptions\UCDASSC\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\UCDASSC\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\GNRLLINK]

[ModelOptions\Cld\ClssNamingOptions\GNRLLINK\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\GNRLLINK\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\RQLINK]

[ModelOptions\Cld\ClssNamingOptions\RQLINK\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\RQLINK\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\RLZSLINK]

[ModelOptions\Cld\ClssNamingOptions\RLZSLINK\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\RLZSLINK\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DEPDLINK]

[ModelOptions\Cld\ClssNamingOptions\DEPDLINK\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DEPDLINK\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMACTV]

[ModelOptions\Cld\ClssNamingOptions\OOMACTV\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMACTV\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\ACDOBST]

[ModelOptions\Cld\ClssNamingOptions\ACDOBST\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\ACDOBST\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\STAT]

[ModelOptions\Cld\ClssNamingOptions\STAT\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\STAT\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DPDNODE]

[ModelOptions\Cld\ClssNamingOptions\DPDNODE\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DPDNODE\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DPDCMPI]

[ModelOptions\Cld\ClssNamingOptions\DPDCMPI\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DPDCMPI\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DPDASSC]

[ModelOptions\Cld\ClssNamingOptions\DPDASSC\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DPDASSC\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMVAR]

[ModelOptions\Cld\ClssNamingOptions\OOMVAR\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\OOMVAR\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\FILO]

[ModelOptions\Cld\ClssNamingOptions\FILO\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=&quot;\/:*?&lt;&gt;|&quot;
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\FILO\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_. &quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\FRMEOBJ]

[ModelOptions\Cld\ClssNamingOptions\FRMEOBJ\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\FRMEOBJ\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\FRMELNK]

[ModelOptions\Cld\ClssNamingOptions\FRMELNK\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\FRMELNK\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DefaultClass]

[ModelOptions\Cld\ClssNamingOptions\DefaultClass\Name]
Template=
MaxLen=254
Case=M
ValidChar=
InvldChar=
AllValid=Yes
NoAccent=No
DefaultChar=_
Script=.convert_name(%Name%,&quot;_&quot;)
ConvTable=

[ModelOptions\Cld\ClssNamingOptions\DefaultClass\Code]
Template=
MaxLen=254
Case=M
ValidChar=&#39;a&#39;-&#39;z&#39;,&#39;A&#39;-&#39;Z&#39;,&#39;0&#39;-&#39;9&#39;,&quot;_&quot;
InvldChar=&quot; &#39;(.)+=*/&quot;
AllValid=Yes
NoAccent=Yes
DefaultChar=_
Script=.convert_code(%Code%,&quot; &quot;)
ConvTable=

[ModelOptions\Generate]

[ModelOptions\Generate\Cdm]
CheckModel=Yes
SaveLinks=Yes
NameToCode=No
Notation=2

[ModelOptions\Generate\Pdm]
CheckModel=Yes
SaveLinks=Yes
ORMapping=No
NameToCode=No
BuildTrgr=No
TablePrefix=
RefrUpdRule=RESTRICT
RefrDelRule=RESTRICT
IndxPKName=%TABLE%_PK
IndxAKName=%TABLE%_AK
IndxFKName=%REFR%_FK
IndxThreshold=
ColnFKName=%.3:PARENT%_%COLUMN%
ColnFKNameUse=No

[ModelOptions\Generate\Xsm]
CheckModel=Yes
SaveLinks=Yes
ORMapping=No
NameToCode=No</a:ModelOptionsText>
<c:ObjectLanguage>
<o:Shortcut Id="o3">
<a:ObjectID>A38C272C-4A4C-4A14-A731-64E3E1DFE3A0</a:ObjectID>
<a:Name>Java</a:Name>
<a:Code>Java</a:Code>
<a:CreationDate>1699542990</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699542990</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:TargetStereotype/>
<a:TargetID>0DEDDB90-46E2-45A0-886E-411709DA0DC9</a:TargetID>
<a:TargetClassID>1811206C-1A4B-11D1-83D9-444553540000</a:TargetClassID>
</o:Shortcut>
</c:ObjectLanguage>
<c:ExtendedModelDefinitions>
<o:Shortcut Id="o4">
<a:ObjectID>E47EA690-633A-4EA2-83CE-B1EA8F5126A6</a:ObjectID>
<a:Name>WSDL for Java</a:Name>
<a:Code>WSDLJava</a:Code>
<a:CreationDate>1699542991</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699542991</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:TargetStereotype/>
<a:TargetID>C8F5F7B2-CF9D-4E98-8301-959BB6E86C8A</a:TargetID>
<a:TargetClassID>186C8AC3-D3DC-11D3-881C-00508B03C75C</a:TargetClassID>
</o:Shortcut>
</c:ExtendedModelDefinitions>
<c:ClassDiagrams>
<o:ClassDiagram Id="o5">
<a:ObjectID>8257FA02-0A5C-4D57-8504-0D9BA4A4F091</a:ObjectID>
<a:Name>DiagrammeClasses_1</a:Name>
<a:Code>DiagrammeClasses_1</a:Code>
<a:CreationDate>1699542991</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699547011</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DisplayPreferences>[DisplayPreferences]

[DisplayPreferences\CLD]

[DisplayPreferences\General]
Adjust to text=Yes
Snap Grid=No
Constrain Labels=Yes
Display Grid=No
Show Page Delimiter=Yes
Grid size=0
Graphic unit=2
Window color=255, 255, 255
Background image=
Background mode=8
Watermark image=
Watermark mode=8
Show watermark on screen=No
Gradient mode=0
Gradient end color=255, 255, 255
Show Swimlane=No
SwimlaneVert=Yes
TreeVert=No
CompDark=0

[DisplayPreferences\Object]
Mode=2
Trunc Length=40
Word Length=40
Word Text=!&quot;&quot;#$%&amp;&#39;()*+,-./:;&lt;=&gt;?@[\]^_`{|}~
Shortcut IntIcon=Yes
Shortcut IntLoct=Yes
Shortcut IntFullPath=No
Shortcut IntLastPackage=Yes
Shortcut ExtIcon=Yes
Shortcut ExtLoct=No
Shortcut ExtFullPath=No
Shortcut ExtLastPackage=Yes
Shortcut ExtIncludeModl=Yes
EObjShowStrn=Yes
ExtendedObject.Comment=No
ExtendedObject.IconPicture=No
ExtendedObject_SymbolLayout=
ELnkShowStrn=Yes
ELnkShowName=Yes
ExtendedLink_SymbolLayout=
File Location=No
PckgShowStrn=Yes
Package.Comment=No
Package.IconPicture=No
Package_SymbolLayout=
Display Model Version=Yes
Class.IconPicture=No
Class_SymbolLayout=
Interface.IconPicture=No
Interface_SymbolLayout=
Port.IconPicture=No
Port_SymbolLayout=
FileObject.IconPicture=No
FileObject_SymbolLayout=
ClssShowSttr=Yes
Class.Comment=No
ClssShowCntr=Yes
ClssShowAttr=Yes
ClssAttrTrun=No
ClssAttrMax=3
ClssShowMthd=Yes
ClssMthdTrun=No
ClssMthdMax=3
ClssShowInnr=Yes
IntfShowSttr=Yes
Interface.Comment=No
IntfShowAttr=Yes
IntfAttrTrun=No
IntfAttrMax=3
IntfShowMthd=Yes
IntfMthdTrun=No
IntfMthdMax=3
IntfShowCntr=Yes
IntfShowInnr=Yes
PortShowName=Yes
PortShowType=No
PortShowMult=No
AttrShowVisi=Yes
AttrVisiFmt=1
AttrShowStrn=Yes
AttrShowDttp=Yes
AttrShowDomn=No
AttrShowInit=Yes
MthdShowVisi=Yes
MthdVisiFmt=1
MthdShowStrn=Yes
MthdShowRttp=Yes
MthdShowParm=Yes
AsscShowName=No
AsscShowCntr=Yes
AsscShowRole=Yes
AsscShowOrdr=Yes
AsscShowMult=Yes
AsscMultStr=Yes
AsscShowStrn=No
GnrlShowName=No
GnrlShowStrn=Yes
GnrlShowCntr=Yes
RlzsShowName=No
RlzsShowStrn=Yes
RlzsShowCntr=Yes
DepdShowName=No
DepdShowStrn=Yes
DepdShowCntr=Yes
RqlkShowName=No
RqlkShowStrn=Yes
RqlkShowCntr=Yes

[DisplayPreferences\Symbol]

[DisplayPreferences\Symbol\FRMEOBJ]
STRNFont=Arial,8,N
STRNFont color=0, 0, 0
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
LABLFont=Arial,8,N
LABLFont color=0, 0, 0
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Width=6000
Height=2000
Brush color=255 255 255
Fill Color=Yes
Brush style=6
Brush bitmap mode=12
Brush gradient mode=64
Brush gradient color=192 192 192
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 255 128 128
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\FRMELNK]
CENTERFont=Arial,8,N
CENTERFont color=0, 0, 0
Line style=1
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Brush color=255 255 255
Fill Color=Yes
Brush style=1
Brush bitmap mode=12
Brush gradient mode=0
Brush gradient color=118 118 118
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 128 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\CLDPCKG]
STRNFont=Arial,8,N
STRNFont color=0, 0, 0
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
LABLFont=Arial,8,N
LABLFont color=0, 0, 0
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Width=4800
Height=3600
Brush color=255 255 192
Fill Color=Yes
Brush style=6
Brush bitmap mode=12
Brush gradient mode=65
Brush gradient color=255 255 255
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 178 178 178
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\CLDCLASS]
STRNFont=Arial,8,N
STRNFont color=0, 0, 0
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
CNTRFont=Arial,8,N
CNTRFont color=0, 0, 0
AttributesFont=Arial,8,N
AttributesFont color=0, 0, 0
ClassPrimaryAttributeFont=Arial,8,U
ClassPrimaryAttributeFont color=0, 0, 0
OperationsFont=Arial,8,N
OperationsFont color=0, 0, 0
InnerClassifiersFont=Arial,8,N
InnerClassifiersFont color=0, 0, 0
LABLFont=Arial,8,N
LABLFont color=0, 0, 0
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Width=4800
Height=3600
Brush color=174 228 255
Fill Color=Yes
Brush style=6
Brush bitmap mode=12
Brush gradient mode=65
Brush gradient color=255 255 255
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 0 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\CLDINTF]
STRNFont=Arial,8,N
STRNFont color=0, 0, 0
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
CNTRFont=Arial,8,N
CNTRFont color=0, 0, 0
AttributesFont=Arial,8,N
AttributesFont color=0, 0, 0
OperationsFont=Arial,8,N
OperationsFont color=0, 0, 0
InnerClassifiersFont=Arial,8,N
InnerClassifiersFont color=0, 0, 0
LABLFont=Arial,8,N
LABLFont color=0, 0, 0
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Width=4800
Height=3600
Brush color=208 208 255
Fill Color=Yes
Brush style=6
Brush bitmap mode=12
Brush gradient mode=65
Brush gradient color=255 255 255
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 128 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\OOMPORT]
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Width=800
Height=800
Brush color=174 228 255
Fill Color=Yes
Brush style=6
Brush bitmap mode=12
Brush gradient mode=65
Brush gradient color=255 255 255
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 0 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\CLDASSC]
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
MULAFont=Arial,8,N
MULAFont color=0, 0, 0
Line style=1
Pen=1 0 0 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\INNERLINK]
Line style=1
Pen=1 0 0 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\CLDACLK]
Line style=1
Pen=2 0 0 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\GNRLLINK]
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
Line style=1
Pen=1 0 128 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\RLZSLINK]
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
Line style=1
Pen=3 0 128 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\RQLINK]
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
Line style=1
Pen=1 0 128 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\DEPDLINK]
DISPNAMEFont=Arial,8,N
DISPNAMEFont color=0, 0, 0
Line style=1
Pen=2 0 128 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\FILO]
NAMEFont=Arial,8,N
NAMEFont color=0, 0, 0
AutoAdjustToText=Yes
Keep aspect=Yes
Keep center=Yes
Keep size=No
Width=2400
Height=2400
Brush color=255 255 255
Fill Color=No
Brush style=1
Brush bitmap mode=12
Brush gradient mode=0
Brush gradient color=118 118 118
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 0 0 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\USRDEPD]
OBJXSTRFont=Arial,8,N
OBJXSTRFont color=0, 0, 0
Line style=1
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Brush color=255 255 255
Fill Color=Yes
Brush style=1
Brush bitmap mode=12
Brush gradient mode=0
Brush gradient color=118 118 118
Brush background image=
Custom shape=
Custom text mode=0
Pen=2 0 128 128 255
Shadow color=192 192 192
Shadow=0

[DisplayPreferences\Symbol\Free Symbol]
Free TextFont=Arial,8,N
Free TextFont color=0, 0, 0
Line style=0
AutoAdjustToText=Yes
Keep aspect=No
Keep center=No
Keep size=No
Brush color=255 255 255
Fill Color=Yes
Brush style=1
Brush bitmap mode=12
Brush gradient mode=0
Brush gradient color=118 118 118
Brush background image=
Custom shape=
Custom text mode=0
Pen=1 0 0 0 255
Shadow color=192 192 192
Shadow=0</a:DisplayPreferences>
<a:PaperSize>(8268, 11693)</a:PaperSize>
<a:PageMargins>((315,354), (433,354))</a:PageMargins>
<a:PageOrientation>1</a:PageOrientation>
<a:PaperSource>15</a:PaperSource>
<c:Symbols>
<o:GeneralizationSymbol Id="o6">
<a:CreationDate>1699545377</a:CreationDate>
<a:ModificationDate>1699545377</a:ModificationDate>
<a:Rect>((34474,-2476), (35474,7124))</a:Rect>
<a:ListOfPoints>((34974,7124),(34974,-2476))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o7"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o8"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o9"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o10">
<a:CreationDate>1699545410</a:CreationDate>
<a:ModificationDate>1699546752</a:ModificationDate>
<a:Rect>((-288,-14551), (712,-8851))</a:Rect>
<a:ListOfPoints>((212,-8851),(212,-14551))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o11"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o12"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o13"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o14">
<a:CreationDate>1699545412</a:CreationDate>
<a:ModificationDate>1699546765</a:ModificationDate>
<a:Rect>((-62237,-14026), (-61237,-7126))</a:Rect>
<a:ListOfPoints>((-61737,-7126),(-61737,-14026))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o15"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o16"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o17"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o18">
<a:CreationDate>1699545419</a:CreationDate>
<a:ModificationDate>1699546258</a:ModificationDate>
<a:Rect>((31187,23011), (50837,24011))</a:Rect>
<a:ListOfPoints>((31187,23511),(50837,23511))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o19"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o20"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o21"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o22">
<a:CreationDate>1699545519</a:CreationDate>
<a:ModificationDate>1699546921</a:ModificationDate>
<a:Rect>((-27313,-30076), (287,-16051))</a:Rect>
<a:ListOfPoints>((287,-16051),(287,-30076),(-27313,-30076))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:InterfaceSymbol Ref="o12"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o23"/>
</c:DestinationSymbol>
<c:Object>
<o:Generalization Ref="o24"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o25">
<a:CreationDate>1699545522</a:CreationDate>
<a:ModificationDate>1699546921</a:ModificationDate>
<a:Rect>((-61513,-29851), (-32413,-16126))</a:Rect>
<a:ListOfPoints>((-61513,-16126),(-61513,-29851),(-32413,-29851))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:InterfaceSymbol Ref="o16"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o23"/>
</c:DestinationSymbol>
<c:Object>
<o:Generalization Ref="o26"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o27">
<a:CreationDate>1699545541</a:CreationDate>
<a:ModificationDate>1699546891</a:ModificationDate>
<a:Rect>((-25888,5049), (-11788,6049))</a:Rect>
<a:ListOfPoints>((-11788,5549),(-25888,5549))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o28"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o29"/>
</c:DestinationSymbol>
<c:Object>
<o:Generalization Ref="o30"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o31">
<a:CreationDate>1699545542</a:CreationDate>
<a:ModificationDate>1699546897</a:ModificationDate>
<a:Rect>((-50713,5687), (-37438,6687))</a:Rect>
<a:ListOfPoints>((-50713,6224),(-39948,6224),(-39948,6149),(-37438,6149))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o32"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o29"/>
</c:DestinationSymbol>
<c:Object>
<o:Generalization Ref="o33"/>
</c:Object>
</o:GeneralizationSymbol>
<o:AssociationSymbol Id="o34">
<a:CreationDate>1699545553</a:CreationDate>
<a:ModificationDate>1699546761</a:ModificationDate>
<a:Rect>((-60912,-6226), (-56753,2771))</a:Rect>
<a:ListOfPoints>((-58777,2771),(-58777,-1312),(-58888,-1312),(-58888,-6226))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o32"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o15"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o35"/>
</c:Object>
</o:AssociationSymbol>
<o:AssociationSymbol Id="o36">
<a:CreationDate>1699545556</a:CreationDate>
<a:ModificationDate>1699546738</a:ModificationDate>
<a:Rect>((-3237,-5626), (736,3374))</a:Rect>
<a:ListOfPoints>((-1288,3374),(-1288,-242),(-1213,-242),(-1213,-5626))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o28"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o11"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o37"/>
</c:Object>
</o:AssociationSymbol>
<o:AssociationSymbol Id="o38">
<a:CreationDate>1699545636</a:CreationDate>
<a:ModificationDate>1699546934</a:ModificationDate>
<a:Rect>((-5112,7349), (-914,19649))</a:Rect>
<a:ListOfPoints>((-3088,7349),(-3088,11063),(-2938,11063),(-2938,19649))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o28"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o39"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o40"/>
</c:Object>
</o:AssociationSymbol>
<o:AssociationSymbol Id="o41">
<a:CreationDate>1699545638</a:CreationDate>
<a:ModificationDate>1699546719</a:ModificationDate>
<a:Rect>((-56487,6824), (-4213,22199))</a:Rect>
<a:ListOfPoints>((-54463,6824),(-54463,22199),(-4213,22199))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o32"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o39"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o42"/>
</c:Object>
</o:AssociationSymbol>
<o:AssociationSymbol Id="o43">
<a:CreationDate>1699545669</a:CreationDate>
<a:ModificationDate>1699545669</a:ModificationDate>
<a:Rect>((2312,20337), (20762,22785))</a:Rect>
<a:ListOfPoints>((20762,21561),(2312,21561))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o19"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o39"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o44"/>
</c:Object>
</o:AssociationSymbol>
<o:AssociationSymbol Id="o45">
<a:CreationDate>1699545670</a:CreationDate>
<a:ModificationDate>1699546351</a:ModificationDate>
<a:SourceTextOffset>(-712, 1937)</a:SourceTextOffset>
<a:Rect>((4712,10424), (16262,17669))</a:Rect>
<a:ListOfPoints>((15962,10424),(15962,16049),(4712,16049))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o46"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o39"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o47"/>
</c:Object>
</o:AssociationSymbol>
<o:AssociationSymbol Id="o48">
<a:CreationDate>1699545681</a:CreationDate>
<a:ModificationDate>1699545681</a:ModificationDate>
<a:Rect>((16787,7787), (32762,10135))</a:Rect>
<a:ListOfPoints>((32762,8961),(16787,8961))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o7"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o46"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o49"/>
</c:Object>
</o:AssociationSymbol>
<o:AssociationSymbol Id="o50">
<a:CreationDate>1699545685</a:CreationDate>
<a:ModificationDate>1699545685</a:ModificationDate>
<a:Rect>((31000,10949), (34824,20549))</a:Rect>
<a:ListOfPoints>((32837,20549),(32837,10949))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>8</a:ArrowStyle>
<a:LineColor>16744448</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N
MULA 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o19"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o7"/>
</c:DestinationSymbol>
<c:Object>
<o:Association Ref="o51"/>
</c:Object>
</o:AssociationSymbol>
<o:RequireLinkSymbol Id="o52">
<a:CreationDate>1699545768</a:CreationDate>
<a:ModificationDate>1699545768</a:ModificationDate>
<a:Rect>((33062,-8701), (34262,-4276))</a:Rect>
<a:ListOfPoints>((33662,-8701),(33662,-4276))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>51</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o53"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o8"/>
</c:DestinationSymbol>
<c:Object>
<o:RequireLink Ref="o54"/>
</c:Object>
</o:RequireLinkSymbol>
<o:GeneralizationSymbol Id="o55">
<a:CreationDate>1699546529</a:CreationDate>
<a:ModificationDate>1699546904</a:ModificationDate>
<a:Rect>((-22057,-6200), (-9682,-5200))</a:Rect>
<a:ListOfPoints>((-9682,-5700),(-22057,-5700))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o11"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o56"/>
</c:DestinationSymbol>
<c:Object>
<o:Generalization Ref="o57"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o58">
<a:CreationDate>1699546531</a:CreationDate>
<a:ModificationDate>1699546913</a:ModificationDate>
<a:Rect>((-53932,-4738), (-34507,-3738))</a:Rect>
<a:ListOfPoints>((-53932,-4238),(-34507,-4238))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o15"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:ClassSymbol Ref="o56"/>
</c:DestinationSymbol>
<c:Object>
<o:Generalization Ref="o59"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o60">
<a:CreationDate>1699546812</a:CreationDate>
<a:ModificationDate>1699546812</a:ModificationDate>
<a:Rect>((-29650,-16279), (-28650,-7354))</a:Rect>
<a:ListOfPoints>((-29150,-7354),(-29150,-16279))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o56"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o61"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o62"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o63">
<a:CreationDate>1699547006</a:CreationDate>
<a:ModificationDate>1699547006</a:ModificationDate>
<a:Rect>((-22451,-19204), (-13526,-13654))</a:Rect>
<a:ListOfPoints>((-13526,-19204),(-13526,-13654),(-22451,-13654))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o64"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o61"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o65"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o66">
<a:CreationDate>1699547008</a:CreationDate>
<a:ModificationDate>1699547008</a:ModificationDate>
<a:Rect>((-44726,-18454), (-33851,-13729))</a:Rect>
<a:ListOfPoints>((-44726,-18454),(-44726,-13729),(-33851,-13729))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o67"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o61"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o68"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o69">
<a:CreationDate>1699547010</a:CreationDate>
<a:ModificationDate>1699547010</a:ModificationDate>
<a:Rect>((-28526,-22204), (-15251,-19579))</a:Rect>
<a:ListOfPoints>((-15251,-19579),(-15251,-22204),(-28526,-22204))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o64"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o70"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o71"/>
</c:Object>
</o:GeneralizationSymbol>
<o:GeneralizationSymbol Id="o72">
<a:CreationDate>1699547011</a:CreationDate>
<a:ModificationDate>1699547011</a:ModificationDate>
<a:Rect>((-45326,-23629), (-25376,-19429))</a:Rect>
<a:ListOfPoints>((-45326,-19429),(-45326,-23629),(-25376,-23629))</a:ListOfPoints>
<a:CornerStyle>1</a:CornerStyle>
<a:ArrowStyle>7</a:ArrowStyle>
<a:LineColor>16744576</a:LineColor>
<a:DashStyle>3</a:DashStyle>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>DISPNAME 0 Arial,8,N</a:FontList>
<c:SourceSymbol>
<o:ClassSymbol Ref="o67"/>
</c:SourceSymbol>
<c:DestinationSymbol>
<o:InterfaceSymbol Ref="o70"/>
</c:DestinationSymbol>
<c:Object>
<o:Realization Ref="o73"/>
</c:Object>
</o:GeneralizationSymbol>
<o:ClassSymbol Id="o46">
<a:CreationDate>1699543066</a:CreationDate>
<a:ModificationDate>1699545298</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((12597,4957), (22279,13945))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o74"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o7">
<a:CreationDate>1699543264</a:CreationDate>
<a:ModificationDate>1699545162</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((28545,4655), (39179,13643))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o75"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o19">
<a:CreationDate>1699543394</a:CreationDate>
<a:ModificationDate>1699545168</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((18417,18829), (35359,25869))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o76"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o39">
<a:CreationDate>1699543522</a:CreationDate>
<a:ModificationDate>1699545181</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-12033,13282), (7457,26166))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o77"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o28">
<a:CreationDate>1699543740</a:CreationDate>
<a:ModificationDate>1699546714</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-13960,1805), (6536,8845))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o78"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o11">
<a:CreationDate>1699543839</a:CreationDate>
<a:ModificationDate>1699546738</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-11685,-9109), (4561,-3041))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o79"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o32">
<a:CreationDate>1699543914</a:CreationDate>
<a:ModificationDate>1699546719</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-67197,2517), (-50179,8583))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o80"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o15">
<a:CreationDate>1699544047</a:CreationDate>
<a:ModificationDate>1699546761</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-68468,-8059), (-51758,-1992))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o81"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o29">
<a:CreationDate>1699544133</a:CreationDate>
<a:ModificationDate>1699546883</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-38268,3603), (-22408,8696))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o82"/>
</c:Object>
</o:ClassSymbol>
<o:InterfaceSymbol Id="o8">
<a:CreationDate>1699544306</a:CreationDate>
<a:ModificationDate>1699545197</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((28634,-5383), (39242,731))</a:Rect>
<a:LineColor>16744576</a:LineColor>
<a:FillColor>16765136</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Interface Ref="o83"/>
</c:Object>
</o:InterfaceSymbol>
<o:InterfaceSymbol Id="o20">
<a:CreationDate>1699544432</a:CreationDate>
<a:ModificationDate>1699546258</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((44737,19778), (51637,24918))</a:Rect>
<a:LineColor>16744576</a:LineColor>
<a:FillColor>16765136</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Interface Ref="o84"/>
</c:Object>
</o:InterfaceSymbol>
<o:InterfaceSymbol Id="o16">
<a:CreationDate>1699544545</a:CreationDate>
<a:ModificationDate>1699546765</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-69101,-16783), (-55173,-12618))</a:Rect>
<a:LineColor>16744576</a:LineColor>
<a:FillColor>16765136</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Interface Ref="o85"/>
</c:Object>
</o:InterfaceSymbol>
<o:InterfaceSymbol Id="o12">
<a:CreationDate>1699544639</a:CreationDate>
<a:ModificationDate>1699546752</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-5788,-17384), (4664,-13217))</a:Rect>
<a:LineColor>16744576</a:LineColor>
<a:FillColor>16765136</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Interface Ref="o86"/>
</c:Object>
</o:InterfaceSymbol>
<o:InterfaceSymbol Id="o23">
<a:CreationDate>1699544710</a:CreationDate>
<a:ModificationDate>1699546921</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-35263,-31672), (-24963,-26532))</a:Rect>
<a:LineColor>16744576</a:LineColor>
<a:FillColor>16765136</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Interface Ref="o87"/>
</c:Object>
</o:InterfaceSymbol>
<o:ClassSymbol Id="o53">
<a:CreationDate>1699544793</a:CreationDate>
<a:ModificationDate>1699545758</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((31186,-15375), (36788,-7729))</a:Rect>
<a:AutoAdjustToText>0</a:AutoAdjustToText>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<a:ManuallyResized>1</a:ManuallyResized>
<c:Object>
<o:Class Ref="o88"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o56">
<a:CreationDate>1699546432</a:CreationDate>
<a:ModificationDate>1699546762</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-35909,-8847), (-21207,-1805))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o89"/>
</c:Object>
</o:ClassSymbol>
<o:InterfaceSymbol Id="o61">
<a:CreationDate>1699546612</a:CreationDate>
<a:ModificationDate>1699546776</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-37563,-16675), (-20545,-11535))</a:Rect>
<a:LineColor>16744576</a:LineColor>
<a:FillColor>16765136</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Interface Ref="o90"/>
</c:Object>
</o:InterfaceSymbol>
<o:ClassSymbol Id="o67">
<a:CreationDate>1699546820</a:CreationDate>
<a:ModificationDate>1699546847</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-47863,-20815), (-43064,-16694))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o91"/>
</c:Object>
</o:ClassSymbol>
<o:ClassSymbol Id="o64">
<a:CreationDate>1699546821</a:CreationDate>
<a:ModificationDate>1699546994</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-16063,-20815), (-10964,-16694))</a:Rect>
<a:LineColor>16744448</a:LineColor>
<a:FillColor>16770222</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
ClassPrimaryAttribute 0 Arial,8,U
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Class Ref="o92"/>
</c:Object>
</o:ClassSymbol>
<o:InterfaceSymbol Id="o70">
<a:CreationDate>1699546851</a:CreationDate>
<a:ModificationDate>1699546851</a:ModificationDate>
<a:IconMode>-1</a:IconMode>
<a:Rect>((-34065,-24438), (-24463,-20271))</a:Rect>
<a:LineColor>16744576</a:LineColor>
<a:FillColor>16765136</a:FillColor>
<a:ShadowColor>12632256</a:ShadowColor>
<a:FontList>STRN 0 Arial,8,N
DISPNAME 0 Arial,8,N
CNTR 0 Arial,8,N
Attributes 0 Arial,8,N
Operations 0 Arial,8,N
LABL 0 Arial,8,N</a:FontList>
<a:BrushStyle>6</a:BrushStyle>
<a:GradientFillMode>65</a:GradientFillMode>
<a:GradientEndColor>16777215</a:GradientEndColor>
<c:Object>
<o:Interface Ref="o93"/>
</c:Object>
</o:InterfaceSymbol>
</c:Symbols>
</o:ClassDiagram>
</c:ClassDiagrams>
<c:DefaultDiagram>
<o:ClassDiagram Ref="o5"/>
</c:DefaultDiagram>
<c:Classes>
<o:Class Id="o74">
<a:ObjectID>314DAFE3-9524-4AF1-8FE9-390FDC94DF14</a:ObjectID>
<a:Name>Cell</a:Name>
<a:Code>Cell</a:Code>
<a:CreationDate>1699543066</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546254</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o94">
<a:ObjectID>AC2B3F4C-72A5-4467-AB27-1A6E109C73C0</a:ObjectID>
<a:Name>name</a:Name>
<a:Code>name</a:Code>
<a:CreationDate>1699543068</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543101</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>char</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o95">
<a:ObjectID>B6D082E0-3076-4A73-AA61-05802E9B2963</a:ObjectID>
<a:Name>ce</a:Name>
<a:Code>ce</a:Code>
<a:CreationDate>1699543068</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543101</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>CellEvent</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o96">
<a:ObjectID>2FB1F696-958C-4D7E-83EC-05F39B934D6D</a:ObjectID>
<a:Name>isShoot</a:Name>
<a:Code>isShoot</a:Code>
<a:CreationDate>1699543129</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543504</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o97">
<a:ObjectID>C56F4064-53DF-4C5C-B924-C2B3D6BB69E6</a:ObjectID>
<a:Name>isMonster</a:Name>
<a:Code>isMonster</a:Code>
<a:CreationDate>1699543129</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543223</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o98">
<a:ObjectID>C85E15B5-8748-47C3-A729-60DFE7ED38EA</a:ObjectID>
<a:Name>isWall</a:Name>
<a:Code>isWall</a:Code>
<a:CreationDate>1699543129</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543512</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o99">
<a:ObjectID>5192FED6-1270-428A-8230-404FA22BE5C6</a:ObjectID>
<a:Name>isEmpty</a:Name>
<a:Code>isEmpty</a:Code>
<a:CreationDate>1699543129</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543235</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o100">
<a:ObjectID>84DE0D39-F406-451B-AAB5-BCFDF5443E30</a:ObjectID>
<a:Name>isExit</a:Name>
<a:Code>isExit</a:Code>
<a:CreationDate>1699543129</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543504</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o75">
<a:ObjectID>AE2207AA-B467-48CC-84CB-2E0E4303AD5E</a:ObjectID>
<a:Name>CellEvent</a:Name>
<a:Code>CellEvent</a:Code>
<a:CreationDate>1699543264</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546254</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o101">
<a:ObjectID>0A6A4A44-55DF-4ECC-A34D-0E8EE6091A4E</a:ObjectID>
<a:Name>coordinate</a:Name>
<a:Code>coordinate</a:Code>
<a:CreationDate>1699543266</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543343</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>Coordinate</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o102">
<a:ObjectID>90319DF0-656D-44D7-A564-8DA02E2FED33</a:ObjectID>
<a:Name>cellInfo</a:Name>
<a:Code>cellInfo</a:Code>
<a:CreationDate>1699543266</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543343</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>CellInfo</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o103">
<a:ObjectID>58D7BA0B-4E74-4144-8214-CCBA50FB5517</a:ObjectID>
<a:Name>turn</a:Name>
<a:Code>turn</a:Code>
<a:CreationDate>1699543266</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543343</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>int</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o104">
<a:ObjectID>78AFB551-2BED-44B1-A5DB-61D4AFB35FC7</a:ObjectID>
<a:Name>isMonster</a:Name>
<a:Code>isMonster</a:Code>
<a:CreationDate>1699543266</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543387</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o105">
<a:ObjectID>6A7760C9-DF07-4829-915D-46FCF98B6CD3</a:ObjectID>
<a:Name>isWall</a:Name>
<a:Code>IsWall__</a:Code>
<a:CreationDate>1699543266</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543492</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o106">
<a:ObjectID>6DC1B341-5B53-4BFC-91FE-A16C809A2101</a:ObjectID>
<a:Name>isEmpty</a:Name>
<a:Code>isEmpty</a:Code>
<a:CreationDate>1699543345</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543492</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o107">
<a:ObjectID>FC20C97F-7201-4009-B9B2-0988B053DB2D</a:ObjectID>
<a:Name>isExit</a:Name>
<a:Code>isExit</a:Code>
<a:CreationDate>1699543345</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543492</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o76">
<a:ObjectID>3AC77D8E-FB0D-433F-8DCD-05EEF59339FA</a:ObjectID>
<a:Name>Coordinate</a:Name>
<a:Code>Coordinate</a:Code>
<a:CreationDate>1699543394</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544764</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o108">
<a:ObjectID>F7C53179-79C4-43A1-83AE-D95C47AD3A60</a:ObjectID>
<a:Name>x</a:Name>
<a:Code>x</a:Code>
<a:CreationDate>1699543400</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543465</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>int</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o109">
<a:ObjectID>A04A56E5-3E80-40A9-8E89-3F1110D20281</a:ObjectID>
<a:Name>y</a:Name>
<a:Code>y</a:Code>
<a:CreationDate>1699543400</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543465</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>int</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o110">
<a:ObjectID>967CDA03-E789-43F0-BF9E-C8D0B2F15553</a:ObjectID>
<a:Name>isValid</a:Name>
<a:Code>isValid</a:Code>
<a:CreationDate>1699543400</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543474</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o111">
<a:ObjectID>FFFFFAAF-1B3C-4D7A-AF54-8574AF776294</a:ObjectID>
<a:Name>compareTo(Coordinate other)</a:Name>
<a:Code>compareTo_CoordinateOther_</a:Code>
<a:CreationDate>1699543400</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543465</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>int</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o112">
<a:ObjectID>BEB5E659-6658-4857-992F-8C4954FA6AC2</a:ObjectID>
<a:Name>equals(Object obj)</a:Name>
<a:Code>equals_ObjectObj_</a:Code>
<a:CreationDate>1699543400</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543465</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o77">
<a:ObjectID>8E118CF2-2F99-443A-B9B3-33BF8152B592</a:ObjectID>
<a:Name>Game</a:Name>
<a:Code>Game</a:Code>
<a:CreationDate>1699543522</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546331</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o113">
<a:ObjectID>A5BAC1F3-43F4-4849-8811-DF15186C7267</a:ObjectID>
<a:Name>gameTreeMap</a:Name>
<a:Code>gameTreeMap</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>TreeMap&lt;Coordinate,Cell&gt;</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o114">
<a:ObjectID>0AC5F16A-B0D1-4171-9BC1-7107C1C50B88</a:ObjectID>
<a:Name>monster</a:Name>
<a:Code>monster</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>Monster</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o115">
<a:ObjectID>0B49C23E-420B-4EB4-99AA-0A01C234B4F4</a:ObjectID>
<a:Name>hunter</a:Name>
<a:Code>hunter</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>Hunter</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o116">
<a:ObjectID>D2217502-90A8-482B-8E82-559E74EA9ED8</a:ObjectID>
<a:Name>sizeX</a:Name>
<a:Code>sizeX</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>int</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o117">
<a:ObjectID>9BDC849A-11E0-4E6E-8B09-04AC0AC9A9C8</a:ObjectID>
<a:Name>sizeY</a:Name>
<a:Code>sizeY</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>int</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o118">
<a:ObjectID>9A72ED1D-3B05-4155-B5AC-389D5010B1F4</a:ObjectID>
<a:Name>initializeBoard</a:Name>
<a:Code>initializeBoard</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o119">
<a:ObjectID>B305DEB3-DB1E-4EC8-AF5F-2FFE841290E8</a:ObjectID>
<a:Name>isMoveValid(int rows, int cols)</a:Name>
<a:Code>isMoveValid_intRows,IntCols_</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o120">
<a:ObjectID>BFE9338A-3C2A-4F67-876F-19F612D279BF</a:ObjectID>
<a:Name>getCoordinateCellInfo(CellInfo c)</a:Name>
<a:Code>getCoordinateCellInfo_CellInfoC_</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>Coordinate</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
<c:ObjectReturnType>
<o:Class Ref="o76"/>
</c:ObjectReturnType>
</o:Operation>
<o:Operation Id="o121">
<a:ObjectID>3EDB836E-DAEC-4CA4-BF49-113318893849</a:ObjectID>
<a:Name>notifyMonsterMove</a:Name>
<a:Code>notifyMonsterMove</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o122">
<a:ObjectID>9C52A5F5-73D6-4F1A-8880-ADC74B65E992</a:ObjectID>
<a:Name>play</a:Name>
<a:Code>play</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o123">
<a:ObjectID>CCBC84C9-D991-45FD-975A-1C95AC30B087</a:ObjectID>
<a:Name>moveMonster(int toRow, int toCol)</a:Name>
<a:Code>moveMonster_intToRow,IntToCol_</a:Code>
<a:CreationDate>1699543524</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543736</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o78">
<a:ObjectID>BA6751F1-063C-4877-B3E9-11E8130DB276</a:ObjectID>
<a:Name>Hunter</a:Name>
<a:Code>Hunter</a:Code>
<a:CreationDate>1699543740</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546331</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o124">
<a:ObjectID>6945BC2C-DC1F-49D3-AA74-7FDD0441C461</a:ObjectID>
<a:Name>hunter</a:Name>
<a:Code>hunter</a:Code>
<a:CreationDate>1699543755</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543830</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>List&lt;Coordinate&gt;</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o125">
<a:ObjectID>CE8A28E5-6BC4-45F3-AABE-A2030BE83C87</a:ObjectID>
<a:Name>hunterStrategy</a:Name>
<a:Code>hunterStrategy</a:Code>
<a:CreationDate>1699543755</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543830</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>HunterStrategy</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o126">
<a:ObjectID>E5B50C12-E981-446E-9289-4634D1B6A7B3</a:ObjectID>
<a:Name>resetHunter</a:Name>
<a:Code>resetHunter</a:Code>
<a:CreationDate>1699543755</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543830</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o127">
<a:ObjectID>C240AFE7-829F-43A1-B523-BB944C51066F</a:ObjectID>
<a:Name>getNbCoordinate</a:Name>
<a:Code>getNbCoordinate</a:Code>
<a:CreationDate>1699543755</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543830</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>int</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o128">
<a:ObjectID>E69D64F6-69EE-4C9B-BFC3-1BF316BA74B6</a:ObjectID>
<a:Name>addCoordinate(Coordinate coordinate)</a:Name>
<a:Code>addCoordinate_CoordinateCoordinate_</a:Code>
<a:CreationDate>1699543755</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543830</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean </a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o79">
<a:ObjectID>914D6FC1-3311-41F3-B023-E605071FD008</a:ObjectID>
<a:Name>HunterStrategy</a:Name>
<a:Code>HunterStrategy</a:Code>
<a:CreationDate>1699543839</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546294</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o129">
<a:ObjectID>563B3A9B-2838-4F58-B292-428BCB92237E</a:ObjectID>
<a:Name>rows</a:Name>
<a:Code>rows</a:Code>
<a:CreationDate>1699543842</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543908</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>int</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o130">
<a:ObjectID>AEB14407-199B-4D7F-8EA5-4E25760319C2</a:ObjectID>
<a:Name>cols</a:Name>
<a:Code>cols</a:Code>
<a:CreationDate>1699543842</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543908</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>int</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o131">
<a:ObjectID>1926C90C-2FD6-448F-ACC1-6CE26BB2F866</a:ObjectID>
<a:Name>grid</a:Name>
<a:Code>grid</a:Code>
<a:CreationDate>1699543842</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543924</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>Cell[]</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
<a:Multiplicity>*</a:Multiplicity>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o132">
<a:ObjectID>1019617F-139B-475C-BD6E-2123C1F32E18</a:ObjectID>
<a:Name>initialize(int nbRows,int nbCols)</a:Name>
<a:Code>initialize_intNbRows,intNbCols_</a:Code>
<a:CreationDate>1699543842</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699543908</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o80">
<a:ObjectID>5848B5A5-5A66-46CD-BB94-76EA68E1CD8D</a:ObjectID>
<a:Name>Monster</a:Name>
<a:Code>Monster</a:Code>
<a:CreationDate>1699543914</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546301</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o133">
<a:ObjectID>BB99C2EE-F53A-43FD-958C-DF0817019C54</a:ObjectID>
<a:Name>monster</a:Name>
<a:Code>monster</a:Code>
<a:CreationDate>1699543927</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544043</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>List&lt;Coordinate&gt;</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o134">
<a:ObjectID>50B225DD-46DC-478F-AAF9-69BC8BA721F8</a:ObjectID>
<a:Name>monsterStrategy</a:Name>
<a:Code>monsterStrategy</a:Code>
<a:CreationDate>1699543927</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544043</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>MonsterStrategy</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o135">
<a:ObjectID>0B976946-D64B-4177-843B-FAA43F8F43F9</a:ObjectID>
<a:Name>isPass(Coordinate coordinate)</a:Name>
<a:Code>isPass_CoordinateCoordinate_</a:Code>
<a:CreationDate>1699543927</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544043</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o136">
<a:ObjectID>8813E487-1C3D-4A23-A3B5-14455F8A697B</a:ObjectID>
<a:Name>resetMonster()</a:Name>
<a:Code>resetMonster__</a:Code>
<a:CreationDate>1699543927</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544043</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void </a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o81">
<a:ObjectID>FF2045F5-AFCC-4650-856C-67D9C64B82E3</a:ObjectID>
<a:Name>MonsterStrategy</a:Name>
<a:Code>MonsterStrategy</a:Code>
<a:CreationDate>1699544047</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546301</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o137">
<a:ObjectID>AA1D75E4-E321-4FBD-9367-AD270FD6E2D8</a:ObjectID>
<a:Name>view</a:Name>
<a:Code>view</a:Code>
<a:CreationDate>1699544049</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544111</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>boolean[]</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
<a:Multiplicity>*</a:Multiplicity>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o138">
<a:ObjectID>6A60583F-A791-4DF5-A396-0F5F9AF23F31</a:ObjectID>
<a:Name>play()</a:Name>
<a:Code>play__</a:Code>
<a:CreationDate>1699544049</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544111</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>Coordinate</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
<c:ObjectReturnType>
<o:Class Ref="o76"/>
</c:ObjectReturnType>
</o:Operation>
<o:Operation Id="o139">
<a:ObjectID>CD80F115-7CAC-4E12-A1C2-178B5611A449</a:ObjectID>
<a:Name>update(ICellEvent arg0)</a:Name>
<a:Code>update_ICellEventArg0_</a:Code>
<a:CreationDate>1699544049</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544111</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o140">
<a:ObjectID>DEF8DCE0-B7FA-4807-B6A0-F16E101595A7</a:ObjectID>
<a:Name>initialize(boolean[][] arg0)</a:Name>
<a:Code>initialize_boolean[][]Arg0_</a:Code>
<a:CreationDate>1699544049</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544111</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o82">
<a:ObjectID>54C06476-D1CA-4763-A560-15A366AC539D</a:ObjectID>
<a:Name>Player</a:Name>
<a:Code>Player</a:Code>
<a:CreationDate>1699544133</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544195</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o141">
<a:ObjectID>9A50C277-9025-4F0E-8C74-400985123F62</a:ObjectID>
<a:Name>name</a:Name>
<a:Code>name</a:Code>
<a:CreationDate>1699544135</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544195</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>String </a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
<c:Operations>
<o:Operation Id="o142">
<a:ObjectID>52109B9D-02BE-4785-86E4-33EB9676FF65</a:ObjectID>
<a:Name>rename(String name)</a:Name>
<a:Code>rename_StringName_</a:Code>
<a:CreationDate>1699544135</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544195</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean </a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o143">
<a:ObjectID>AB03FA97-6746-4C34-9667-528F537E681E</a:ObjectID>
<a:Name>alreadyTake(String name)</a:Name>
<a:Code>alreadyTake_StringName_</a:Code>
<a:CreationDate>1699544135</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544195</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>boolean </a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o88">
<a:ObjectID>B0DF0790-7359-4347-8447-910F93389BB8</a:ObjectID>
<a:Name>CellInfo</a:Name>
<a:Code>CellInfo</a:Code>
<a:CreationDate>1699544793</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544910</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:Stereotype>Enum</a:Stereotype>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Attributes>
<o:Attribute Id="o144">
<a:ObjectID>09CC3A6A-A0E1-4EF7-9EA2-88DA0832CE84</a:ObjectID>
<a:Name>EMPTY</a:Name>
<a:Code>empty</a:Code>
<a:CreationDate>1699544795</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544910</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>EnumConstant</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o145">
<a:ObjectID>9ADEB919-8729-463D-879C-BABF48D0B911</a:ObjectID>
<a:Name>WALL</a:Name>
<a:Code>wall</a:Code>
<a:CreationDate>1699544795</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544910</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>EnumConstant</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o146">
<a:ObjectID>4D6C206E-002E-4B22-99D5-58A9EE923EC9</a:ObjectID>
<a:Name>MONSTER</a:Name>
<a:Code>monster</a:Code>
<a:CreationDate>1699544795</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544910</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>EnumConstant</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o147">
<a:ObjectID>A5312BBC-2188-4755-BD22-589434740410</a:ObjectID>
<a:Name>HUNTER</a:Name>
<a:Code>hunter</a:Code>
<a:CreationDate>1699544795</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544910</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>EnumConstant</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
<o:Attribute Id="o148">
<a:ObjectID>19BDE28A-092B-4C2A-AA40-BE19F5FF5B7F</a:ObjectID>
<a:Name>EXIT</a:Name>
<a:Code>exit</a:Code>
<a:CreationDate>1699544795</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544910</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:DataType>EnumConstant</a:DataType>
<a:Attribute.Visibility>-</a:Attribute.Visibility>
</o:Attribute>
</c:Attributes>
</o:Class>
<o:Class Id="o89">
<a:ObjectID>6D9754BA-C8AF-4485-9914-A103188E5F8A</a:ObjectID>
<a:Name>Subject</a:Name>
<a:Code>Subject</a:Code>
<a:CreationDate>1699546432</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546512</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<c:Operations>
<o:Operation Id="o149">
<a:ObjectID>5B13D4E3-DFA0-4D11-9696-C374E953811E</a:ObjectID>
<a:Name>attach(Observer obj)</a:Name>
<a:Code>attach_ObserverObj_</a:Code>
<a:CreationDate>1699546434</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546512</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o150">
<a:ObjectID>E6A1FF03-36FA-454E-8FF1-E66DF893419D</a:ObjectID>
<a:Name>detach(Observer obs)</a:Name>
<a:Code>detach_ObserverObs_</a:Code>
<a:CreationDate>1699546434</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546512</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o151">
<a:ObjectID>C64E5D36-3FE9-4460-9ABD-672C9014E505</a:ObjectID>
<a:Name>notifyObserver</a:Name>
<a:Code>notifyObserver</a:Code>
<a:CreationDate>1699546434</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546512</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
<o:Operation Id="o152">
<a:ObjectID>3670A596-890E-4632-AFFD-9AC614A2AAAF</a:ObjectID>
<a:Name>notifyObserver(Object data)</a:Name>
<a:Code>notifyObserver_ObjectData_</a:Code>
<a:CreationDate>1699546434</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546512</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:TemplateBody>%DefaultBody%</a:TemplateBody>
</o:Operation>
</c:Operations>
</o:Class>
<o:Class Id="o91">
<a:ObjectID>56F6A265-324A-48A6-85FC-6D47FF1B8394</a:ObjectID>
<a:Name>HunterView</a:Name>
<a:Code>HunterView</a:Code>
<a:CreationDate>1699546820</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546984</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
</o:Class>
<o:Class Id="o92">
<a:ObjectID>3A07B768-CDD6-40A5-86AD-4C0E3A8D2C12</a:ObjectID>
<a:Name>MonsterView</a:Name>
<a:Code>MonsterView</a:Code>
<a:CreationDate>1699546821</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546992</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
</o:Class>
</c:Classes>
<c:Interfaces>
<o:Interface Id="o83">
<a:ObjectID>59C47141-A65C-4B58-90EB-9EC87666420C</a:ObjectID>
<a:Name>ICellEvent</a:Name>
<a:Code>ICellEvent</a:Code>
<a:CreationDate>1699544306</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544417</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<a:Classifier.Abstract>1</a:Classifier.Abstract>
<c:Operations>
<o:Operation Id="o153">
<a:ObjectID>ADEE1CB3-19B4-4E71-847D-B46B0A1286DA</a:ObjectID>
<a:Name>getState</a:Name>
<a:Code>getState</a:Code>
<a:CreationDate>1699544357</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544417</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>CellInfo</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
<o:Operation Id="o154">
<a:ObjectID>73780020-CB50-4D1F-BE8A-43A5971B3782</a:ObjectID>
<a:Name>getTurn</a:Name>
<a:Code>getTurn</a:Code>
<a:CreationDate>1699544357</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544417</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>int</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
<o:Operation Id="o155">
<a:ObjectID>22743D8E-608B-421D-8047-165C90BF5E2B</a:ObjectID>
<a:Name>getCoord</a:Name>
<a:Code>getCoord</a:Code>
<a:CreationDate>1699544357</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544417</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>Coordinate</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
<c:ObjectReturnType>
<o:Class Ref="o76"/>
</c:ObjectReturnType>
</o:Operation>
</c:Operations>
</o:Interface>
<o:Interface Id="o84">
<a:ObjectID>4753E3A8-1479-4F94-AE4A-00A3F0120171</a:ObjectID>
<a:Name>ICoordinate</a:Name>
<a:Code>ICoordinate</a:Code>
<a:CreationDate>1699544432</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544530</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<a:Classifier.Abstract>1</a:Classifier.Abstract>
<c:Operations>
<o:Operation Id="o156">
<a:ObjectID>3C6A8713-68E1-42AD-8FF8-9280E07E75AA</a:ObjectID>
<a:Name>getRow</a:Name>
<a:Code>getRow</a:Code>
<a:CreationDate>1699544457</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544530</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>int</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
<o:Operation Id="o157">
<a:ObjectID>39F386ED-4C05-4AB4-A146-F4C144147607</a:ObjectID>
<a:Name>getCol</a:Name>
<a:Code>getCol</a:Code>
<a:CreationDate>1699544457</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544530</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>int</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
</c:Operations>
</o:Interface>
<o:Interface Id="o85">
<a:ObjectID>8B79D664-7C58-4B90-9CC5-2B80C2DFE0A2</a:ObjectID>
<a:Name>IHunterStrategy</a:Name>
<a:Code>IHunterStrategy</a:Code>
<a:CreationDate>1699544545</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544622</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<a:Classifier.Abstract>1</a:Classifier.Abstract>
<c:Operations>
<o:Operation Id="o158">
<a:ObjectID>EFB959F7-C569-4A01-AD3C-AF2EE0F9355B</a:ObjectID>
<a:Name>initialize(nbRows,nbCols)</a:Name>
<a:Code>initialize_nbRows,nbCols_</a:Code>
<a:CreationDate>1699544555</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544615</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
</c:Operations>
</o:Interface>
<o:Interface Id="o86">
<a:ObjectID>168CE5B5-7E7C-4CB2-845C-B78CFE07A817</a:ObjectID>
<a:Name>IMonsterStrategy</a:Name>
<a:Code>IMonsterStrategy</a:Code>
<a:CreationDate>1699544639</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544671</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<a:Classifier.Abstract>1</a:Classifier.Abstract>
<c:Operations>
<o:Operation Id="o159">
<a:ObjectID>F1CCED45-1B5E-4D7A-9759-2BF4AA0F7D0F</a:ObjectID>
<a:Name>initialize(maze)</a:Name>
<a:Code>initialize_maze_</a:Code>
<a:CreationDate>1699544640</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544671</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
</c:Operations>
</o:Interface>
<o:Interface Id="o87">
<a:ObjectID>C09F41CA-2244-4839-A47D-573D59DFD003</a:ObjectID>
<a:Name>IStrategy</a:Name>
<a:Code>IStrategy</a:Code>
<a:CreationDate>1699544710</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544764</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<a:Classifier.Abstract>1</a:Classifier.Abstract>
<c:Operations>
<o:Operation Id="o160">
<a:ObjectID>0F431501-2745-43B9-A1A1-8CF60622BBF8</a:ObjectID>
<a:Name>play()</a:Name>
<a:Code>play__</a:Code>
<a:CreationDate>1699544711</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544764</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>Coordinate</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
<c:ObjectReturnType>
<o:Class Ref="o76"/>
</c:ObjectReturnType>
</o:Operation>
<o:Operation Id="o161">
<a:ObjectID>69E2E532-2644-466E-9DC8-649149887EF9</a:ObjectID>
<a:Name>update()</a:Name>
<a:Code>update__</a:Code>
<a:CreationDate>1699544711</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699544764</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>CellEvent</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
<c:ObjectReturnType>
<o:Class Ref="o75"/>
</c:ObjectReturnType>
</o:Operation>
</c:Operations>
</o:Interface>
<o:Interface Id="o90">
<a:ObjectID>2FCF1503-AAA6-4D54-A129-F1C488C2F2DA</a:ObjectID>
<a:Name>Observer</a:Name>
<a:Code>Observer</a:Code>
<a:CreationDate>1699546612</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546699</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<a:Classifier.Abstract>1</a:Classifier.Abstract>
<c:Operations>
<o:Operation Id="o162">
<a:ObjectID>CE2B5FE6-BCEE-4D01-AD77-E6918328E8A1</a:ObjectID>
<a:Name>update(Subject subj)</a:Name>
<a:Code>update_SubjectSubj_</a:Code>
<a:CreationDate>1699546614</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546699</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
<o:Operation Id="o163">
<a:ObjectID>DA370BB4-4F93-42FD-BB29-286F7CCE7D30</a:ObjectID>
<a:Name>update(Subject subj, Object data)</a:Name>
<a:Code>update_SubjectSubj,ObjectData_</a:Code>
<a:CreationDate>1699546614</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546699</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
</c:Operations>
</o:Interface>
<o:Interface Id="o93">
<a:ObjectID>1F86DF7C-2B3E-47CA-A014-3F7B1CED146B</a:ObjectID>
<a:Name>IView</a:Name>
<a:Code>IView</a:Code>
<a:CreationDate>1699546851</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546873</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:UseParentNamespace>0</a:UseParentNamespace>
<a:Classifier.Abstract>1</a:Classifier.Abstract>
<c:Operations>
<o:Operation Id="o164">
<a:ObjectID>27147CF5-91AD-4C8F-879E-BB0F71CB582F</a:ObjectID>
<a:Name>displayGame</a:Name>
<a:Code>displayGame</a:Code>
<a:CreationDate>1699546853</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546873</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:ReturnType>void</a:ReturnType>
<a:Operation.Abstract>1</a:Operation.Abstract>
</o:Operation>
</c:Operations>
</o:Interface>
</c:Interfaces>
<c:Associations>
<o:Association Id="o35">
<a:ObjectID>BC52DBC7-CA36-4754-B576-688C92C0903D</a:ObjectID>
<a:Name>Association_1</a:Name>
<a:Code>association1</a:Code>
<a:CreationDate>1699545553</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546301</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..1</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..0</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,276={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,6=&lt;None&gt;
{78C31404-0EE5-4FD0-9038-EE396B305F05},roleBContainer,6=&lt;None&gt;

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o81"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o80"/>
</c:Object2>
</o:Association>
<o:Association Id="o37">
<a:ObjectID>FCF2C8BA-0D30-4B98-B8F3-DFCC263A4D97</a:ObjectID>
<a:Name>Association_2</a:Name>
<a:Code>association2</a:Code>
<a:CreationDate>1699545556</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546294</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..1</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..0</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,276={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,6=&lt;None&gt;
{78C31404-0EE5-4FD0-9038-EE396B305F05},roleBContainer,6=&lt;None&gt;

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o79"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o78"/>
</c:Object2>
</o:Association>
<o:Association Id="o40">
<a:ObjectID>AD4E80E2-FA45-4BAB-AACB-2A6D57FBE146</a:ObjectID>
<a:Name>Association_3</a:Name>
<a:Code>association3</a:Code>
<a:CreationDate>1699545636</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546331</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..0</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..1</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,276={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,6=&lt;None&gt;
{78C31404-0EE5-4FD0-9038-EE396B305F05},roleBContainer,6=&lt;None&gt;

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o77"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o78"/>
</c:Object2>
</o:Association>
<o:Association Id="o42">
<a:ObjectID>844C107B-DF20-46BA-B4D5-1D47DD31F326</a:ObjectID>
<a:Name>Association_4</a:Name>
<a:Code>association4</a:Code>
<a:CreationDate>1699545638</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546087</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..0</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..1</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,276={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,6=&lt;None&gt;
{78C31404-0EE5-4FD0-9038-EE396B305F05},roleBContainer,6=&lt;None&gt;

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o77"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o80"/>
</c:Object2>
</o:Association>
<o:Association Id="o44">
<a:ObjectID>3D5630F3-DA75-4C9C-8282-02C51759C85D</a:ObjectID>
<a:Name>Association_5</a:Name>
<a:Code>association5</a:Code>
<a:CreationDate>1699545669</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545669</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..1</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..*</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,224={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,17=java.util.HashSet

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o77"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o76"/>
</c:Object2>
</o:Association>
<o:Association Id="o47">
<a:ObjectID>90B18083-244E-4C2C-A0C5-3EA7DF650271</a:ObjectID>
<a:Name>Association_6</a:Name>
<a:Code>association6</a:Code>
<a:CreationDate>1699545670</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546231</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..0</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..*</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,224={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,17=java.util.HashSet

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o77"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o74"/>
</c:Object2>
</o:Association>
<o:Association Id="o49">
<a:ObjectID>E210350C-5493-4BEE-AA38-BEDE5177170C</a:ObjectID>
<a:Name>Association_7</a:Name>
<a:Code>association7</a:Code>
<a:CreationDate>1699545681</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546254</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..0</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..*</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,224={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,17=java.util.HashSet

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o74"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o75"/>
</c:Object2>
</o:Association>
<o:Association Id="o51">
<a:ObjectID>889002A0-575D-455F-A167-C5A74E4DC912</a:ObjectID>
<a:Name>Association_8</a:Name>
<a:Code>association8</a:Code>
<a:CreationDate>1699545685</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545685</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:RoleAMultiplicity>0..1</a:RoleAMultiplicity>
<a:RoleBMultiplicity>0..*</a:RoleBMultiplicity>
<a:ExtendedAttributesText>{0DEDDB90-46E2-45A0-886E-411709DA0DC9},Java,224={72FA5C48-5524-4DF7-8187-ABB19AB5AF9E},roleAContainer,6=&lt;None&gt;
{F6FFC71C-C472-4261-A710-B0BCC0BF4D58},roleAImplementationClass,6=&lt;None&gt;
{C11C9F66-6453-43A2-8824-6654518CF65A},roleBImplementationClass,17=java.util.HashSet

</a:ExtendedAttributesText>
<c:Object1>
<o:Class Ref="o75"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o76"/>
</c:Object2>
</o:Association>
</c:Associations>
<c:Generalizations>
<o:Generalization Id="o24">
<a:ObjectID>A2CEF685-8A76-4B23-978A-1792786A2EB9</a:ObjectID>
<a:Name>Generalisation_1</a:Name>
<a:Code>Generalisation_1</a:Code>
<a:CreationDate>1699545519</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545519</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o87"/>
</c:Object1>
<c:Object2>
<o:Interface Ref="o86"/>
</c:Object2>
</o:Generalization>
<o:Generalization Id="o26">
<a:ObjectID>7ECF21C7-9F75-4821-8448-059712387DA9</a:ObjectID>
<a:Name>Generalisation_2</a:Name>
<a:Code>Generalisation_2</a:Code>
<a:CreationDate>1699545522</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545522</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o87"/>
</c:Object1>
<c:Object2>
<o:Interface Ref="o85"/>
</c:Object2>
</o:Generalization>
<o:Generalization Id="o30">
<a:ObjectID>05DB8C8C-56D4-4CD0-B84B-D1B9C5F36763</a:ObjectID>
<a:Name>Generalisation_3</a:Name>
<a:Code>Generalisation_3</a:Code>
<a:CreationDate>1699545541</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545541</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Class Ref="o82"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o78"/>
</c:Object2>
</o:Generalization>
<o:Generalization Id="o33">
<a:ObjectID>127AE669-A601-4376-9E14-43B240FCEC70</a:ObjectID>
<a:Name>Generalisation_4</a:Name>
<a:Code>Generalisation_4</a:Code>
<a:CreationDate>1699545542</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545542</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Class Ref="o82"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o80"/>
</c:Object2>
</o:Generalization>
<o:Generalization Id="o57">
<a:ObjectID>2F2D1E42-2858-4979-83A1-66B973831A1E</a:ObjectID>
<a:Name>Generalisation_5</a:Name>
<a:Code>Generalisation_5</a:Code>
<a:CreationDate>1699546529</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546529</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Class Ref="o89"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o79"/>
</c:Object2>
</o:Generalization>
<o:Generalization Id="o59">
<a:ObjectID>E9EA03F8-02CF-45A5-A93C-AB1AD457E402</a:ObjectID>
<a:Name>Generalisation_6</a:Name>
<a:Code>Generalisation_6</a:Code>
<a:CreationDate>1699546531</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546531</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Class Ref="o89"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o81"/>
</c:Object2>
</o:Generalization>
</c:Generalizations>
<c:Realizations>
<o:Realization Id="o9">
<a:ObjectID>19D57FBE-FF0C-432E-937D-94413F287A6D</a:ObjectID>
<a:Name>Realisation_1</a:Name>
<a:Code>Realisation_1</a:Code>
<a:CreationDate>1699545377</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545377</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o83"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o75"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o13">
<a:ObjectID>8C1C858F-1158-47DC-BA7D-528660DEBC71</a:ObjectID>
<a:Name>Realisation_2</a:Name>
<a:Code>Realisation_2</a:Code>
<a:CreationDate>1699545410</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545410</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o86"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o79"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o17">
<a:ObjectID>2A01CDA5-81BF-49A4-B695-7EA60525099D</a:ObjectID>
<a:Name>Realisation_3</a:Name>
<a:Code>Realisation_3</a:Code>
<a:CreationDate>1699545412</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545412</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o85"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o81"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o21">
<a:ObjectID>2938CF1A-1120-481B-B4FE-275D1BF7A451</a:ObjectID>
<a:Name>Realisation_4</a:Name>
<a:Code>Realisation_4</a:Code>
<a:CreationDate>1699545419</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545419</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o84"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o76"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o62">
<a:ObjectID>55FF410B-040A-4D2C-B49F-EE98D5A4D32A</a:ObjectID>
<a:Name>Realisation_5</a:Name>
<a:Code>Realisation_5</a:Code>
<a:CreationDate>1699546812</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699546812</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o90"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o89"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o65">
<a:ObjectID>E5F3B96A-716D-4C3E-8624-FF43E09EDF3A</a:ObjectID>
<a:Name>Realisation_6</a:Name>
<a:Code>Realisation_6</a:Code>
<a:CreationDate>1699547006</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699547006</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o90"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o92"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o68">
<a:ObjectID>34A91763-009D-4E41-955A-B7815B1FF49B</a:ObjectID>
<a:Name>Realisation_7</a:Name>
<a:Code>Realisation_7</a:Code>
<a:CreationDate>1699547008</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699547008</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o90"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o91"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o71">
<a:ObjectID>A84C18D5-3879-4D99-8EED-2B1F7FAFCE5E</a:ObjectID>
<a:Name>Realisation_8</a:Name>
<a:Code>Realisation_8</a:Code>
<a:CreationDate>1699547010</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699547010</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o93"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o92"/>
</c:Object2>
</o:Realization>
<o:Realization Id="o73">
<a:ObjectID>4CAF91D5-4040-4939-A11D-4ABD522348B6</a:ObjectID>
<a:Name>Realisation_9</a:Name>
<a:Code>Realisation_9</a:Code>
<a:CreationDate>1699547011</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699547011</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o93"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o91"/>
</c:Object2>
</o:Realization>
</c:Realizations>
<c:RequireLinks>
<o:RequireLink Id="o54">
<a:ObjectID>9A1E2C8B-F13D-4E27-8331-34905D252924</a:ObjectID>
<a:Name>LienPrerequis_1</a:Name>
<a:Code>LienPrerequis_1</a:Code>
<a:CreationDate>1699545768</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699545768</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<c:Object1>
<o:Interface Ref="o83"/>
</c:Object1>
<c:Object2>
<o:Class Ref="o88"/>
</c:Object2>
</o:RequireLink>
</c:RequireLinks>
<c:TargetModels>
<o:TargetModel Id="o165">
<a:ObjectID>1AB9A5A9-4501-4314-A7F8-ED539382E1D7</a:ObjectID>
<a:Name>Java</a:Name>
<a:Code>Java</a:Code>
<a:CreationDate>1699542990</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699542990</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:TargetModelURL>file:///%_OBJLANG%/java5-j2ee14.xol</a:TargetModelURL>
<a:TargetModelID>0DEDDB90-46E2-45A0-886E-411709DA0DC9</a:TargetModelID>
<a:TargetModelClassID>1811206C-1A4B-11D1-83D9-444553540000</a:TargetModelClassID>
<c:SessionShortcuts>
<o:Shortcut Ref="o3"/>
</c:SessionShortcuts>
</o:TargetModel>
<o:TargetModel Id="o166">
<a:ObjectID>4B411AB4-90CF-484A-A461-999E19B8F66E</a:ObjectID>
<a:Name>WSDL for Java</a:Name>
<a:Code>WSDLJava</a:Code>
<a:CreationDate>1699542991</a:CreationDate>
<a:Creator>iutinfo</a:Creator>
<a:ModificationDate>1699542991</a:ModificationDate>
<a:Modifier>iutinfo</a:Modifier>
<a:TargetModelURL>file:///%_XEM%/WSDLJ2EE.xem</a:TargetModelURL>
<a:TargetModelID>C8F5F7B2-CF9D-4E98-8301-959BB6E86C8A</a:TargetModelID>
<a:TargetModelClassID>186C8AC3-D3DC-11D3-881C-00508B03C75C</a:TargetModelClassID>
<c:SessionShortcuts>
<o:Shortcut Ref="o4"/>
</c:SessionShortcuts>
</o:TargetModel>
</c:TargetModels>
</o:Model>
</c:Children>
</o:RootObject>

</Model>