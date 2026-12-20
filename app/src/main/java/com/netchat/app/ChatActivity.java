package com.netchat.app;

import android.Manifest;
import android.animation.*;
import android.app.*;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.*;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.*;
import android.graphics.*;
import android.graphics.drawable.*;
import android.media.*;
import android.media.MediaPlayer;
import android.net.*;
import android.net.Uri;
import android.os.*;
import android.os.Build;
import android.os.Bundle;
import android.provider.MediaStore;
import android.speech.RecognitionListener;
import android.speech.RecognizerIntent;
import android.speech.SpeechRecognizer;
import android.text.*;
import android.text.Editable;
import android.text.TextWatcher;
import android.text.style.*;
import android.util.*;
import android.view.*;
import android.view.View;
import android.view.View.*;
import android.view.animation.*;
import android.webkit.*;
import android.widget.*;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.BaseAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;
import androidx.annotation.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bumptech.glide.Glide;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.GenericTypeIndicator;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FileDownloadTask;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.OnProgressListener;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.io.File;
import java.io.InputStream;
import java.text.*;
import java.text.SimpleDateFormat;
import java.util.*;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Timer;
import java.util.TimerTask;
import java.util.regex.*;
import org.json.*;

public class ChatActivity extends AppCompatActivity {
	
	public final int REQ_CD_CAMERA = 101;
	public final int REQ_CD_FILEPICKER = 102;
	public final int REQ_CD_FILES = 103;
	public final int REQ_CD_ARCHIVE = 104;
	
	private Timer _timer = new Timer();
	private FirebaseDatabase _firebase = FirebaseDatabase.getInstance();
	private FirebaseStorage _firebase_storage = FirebaseStorage.getInstance();
	
	private HashMap<String, Object> map = new HashMap<>();
	private String chatKey = "";
	private HashMap<String, Object> chat = new HashMap<>();
	private String Path = "";
	private double Duration = 0;
	private String Description = "";
	private double Size = 0;
	private String Fhoto = "";
	private boolean Writing = false;
	private double Position = 0;
	private String Online = "";
	private boolean Updated = false;
	private String childkey = "";
	private String digitando = "";
	private String membros = "";
	private String format = "";
	private boolean isGroups = false;
	private String dono = "";
	private HashMap<String, Object> headers = new HashMap<>();
	private HashMap<String, Object> params = new HashMap<>();
	private double total_membros = 0;
	private double random = 0;
	private double size = 0;
	private HashMap<String, Object> info = new HashMap<>();
	private String token = "";
	private HashMap<String, Object> fcm = new HashMap<>();
	private String recente = "";
	private double limited = 0;
	private boolean dark = false;
	
	private ArrayList<HashMap<String, Object>> listChat = new ArrayList<>();
	private ArrayList<String> str = new ArrayList<>();
	private ArrayList<String> contas = new ArrayList<>();
	
	private LinearLayout linear1;
	private LinearLayout linear_actionbar;
	private LinearLayout linear_background;
	private ImageView icon_finish_room;
	private ImageView imageview1;
	private LinearLayout linear5;
	private TextView textview1;
	private TextView text_online_user;
	private LinearLayout linear_loading;
	private LinearLayout linear_send_msg;
	private ListView listview1;
	private TextView text_file_size;
	private LinearLayout linear_reply_info;
	private LinearLayout linear_send_audio;
	private LinearLayout linear_erro_message;
	private LinearLayout linear_edit_msg;
	private LinearLayout linear_border_send;
	private LinearLayout linear9;
	private ImageView icon_cloose_reply;
	private TextView text_name_reply;
	private TextView text_msg_reply;
	private ImageView imageview5;
	private TextView text_min_duration;
	private TextView text_seg_durararion;
	private TextView text_duration_audio;
	private LinearLayout linear_cancel_audio;
	private LinearLayout linear_upload_audio;
	private TextView textview3;
	private ImageView icon_cancel_audio;
	private ImageView imageview6;
	private ImageView imageview7;
	private TextView textview5;
	private ImageView imageview4;
	private TextView textview4;
	private EditText edittext1;
	private ImageView imageview3;
	private LinearLayout linear_button_send;
	private ImageView imageview2;
	
	private Calendar date = Calendar.getInstance();
	private FirebaseAuth Authentication;
	private OnCompleteListener<AuthResult> _Authentication_create_user_listener;
	private OnCompleteListener<AuthResult> _Authentication_sign_in_listener;
	private OnCompleteListener<Void> _Authentication_reset_password_listener;
	private OnCompleteListener<Void> Authentication_updateEmailListener;
	private OnCompleteListener<Void> Authentication_updatePasswordListener;
	private OnCompleteListener<Void> Authentication_emailVerificationSentListener;
	private OnCompleteListener<Void> Authentication_deleteUserListener;
	private OnCompleteListener<Void> Authentication_updateProfileListener;
	private OnCompleteListener<AuthResult> Authentication_phoneAuthListener;
	private OnCompleteListener<AuthResult> Authentication_googleSignInListener;
	private DatabaseReference Contas = _firebase.getReference("Contas");
	private ChildEventListener _Contas_child_listener;
	private SharedPreferences data;
	private TimerTask loading;
	private Intent intent = new Intent();
	private AlertDialog.Builder Dialog;
	private SpeechRecognizer Recording;
	private StorageReference Audios = _firebase_storage.getReference("Audios");
	private OnCompleteListener<Uri> _Audios_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _Audios_download_success_listener;
	private OnSuccessListener _Audios_delete_success_listener;
	private OnProgressListener _Audios_upload_progress_listener;
	private OnProgressListener _Audios_download_progress_listener;
	private OnFailureListener _Audios_failure_listener;
	private MediaPlayer mediaPlayer;
	private Intent Camera = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
	private File _file_Camera;
	private Intent FilePicker = new Intent(Intent.ACTION_GET_CONTENT);
	private StorageReference Fotos = _firebase_storage.getReference("Fotos");
	private OnCompleteListener<Uri> _Fotos_upload_success_listener;
	private OnSuccessListener<FileDownloadTask.TaskSnapshot> _Fotos_download_success_listener;
	private OnSuccessListener _Fotos_delete_success_listener;
	private OnProgressListener _Fotos_upload_progress_listener;
	private OnProgressListener _Fotos_download_progress_listener;
	private OnFailureListener _Fotos_failure_listener;
	private SharedPreferences fhoto;
	private SharedPreferences name;
	private DatabaseReference Chat = _firebase.getReference("Chat");
	private ChildEventListener _Chat_child_listener;
	private DatabaseReference Digitando = _firebase.getReference("Digitando");
	private ChildEventListener _Digitando_child_listener;
	private RequestNetwork ChatGPT;
	private RequestNetwork.RequestListener _ChatGPT_request_listener;
	private Intent Files = new Intent(Intent.ACTION_GET_CONTENT);
	private Intent Archive = new Intent(Intent.ACTION_GET_CONTENT);
	private RequestNetwork FCM;
	private RequestNetwork.RequestListener _FCM_request_listener;
	private SharedPreferences fordark;
	
	@Override
	protected void onCreate(Bundle _savedInstanceState) {
		super.onCreate(_savedInstanceState);
		setContentView(R.layout.chat);
		initialize(_savedInstanceState);
		FirebaseApp.initializeApp(this);
		
		if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.WRITE_EXTERNAL_STORAGE) == PackageManager.PERMISSION_DENIED
		|| ContextCompat.checkSelfPermission(this, Manifest.permission.RECORD_AUDIO) == PackageManager.PERMISSION_DENIED) {
			ActivityCompat.requestPermissions(this, new String[] {Manifest.permission.CAMERA, Manifest.permission.READ_EXTERNAL_STORAGE, Manifest.permission.WRITE_EXTERNAL_STORAGE, Manifest.permission.RECORD_AUDIO}, 1000);
		} else {
			initializeLogic();
		}
	}
	
	@Override
	public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
		super.onRequestPermissionsResult(requestCode, permissions, grantResults);
		if (requestCode == 1000) {
			initializeLogic();
		}
	}
	
	private void initialize(Bundle _savedInstanceState) {
		linear1 = findViewById(R.id.linear1);
		linear_actionbar = findViewById(R.id.linear_actionbar);
		linear_background = findViewById(R.id.linear_background);
		icon_finish_room = findViewById(R.id.icon_finish_room);
		imageview1 = findViewById(R.id.imageview1);
		linear5 = findViewById(R.id.linear5);
		textview1 = findViewById(R.id.textview1);
		text_online_user = findViewById(R.id.text_online_user);
		linear_loading = findViewById(R.id.linear_loading);
		linear_send_msg = findViewById(R.id.linear_send_msg);
		listview1 = findViewById(R.id.listview1);
		text_file_size = findViewById(R.id.text_file_size);
		linear_reply_info = findViewById(R.id.linear_reply_info);
		linear_send_audio = findViewById(R.id.linear_send_audio);
		linear_erro_message = findViewById(R.id.linear_erro_message);
		linear_edit_msg = findViewById(R.id.linear_edit_msg);
		linear_border_send = findViewById(R.id.linear_border_send);
		linear9 = findViewById(R.id.linear9);
		icon_cloose_reply = findViewById(R.id.icon_cloose_reply);
		text_name_reply = findViewById(R.id.text_name_reply);
		text_msg_reply = findViewById(R.id.text_msg_reply);
		imageview5 = findViewById(R.id.imageview5);
		text_min_duration = findViewById(R.id.text_min_duration);
		text_seg_durararion = findViewById(R.id.text_seg_durararion);
		text_duration_audio = findViewById(R.id.text_duration_audio);
		linear_cancel_audio = findViewById(R.id.linear_cancel_audio);
		linear_upload_audio = findViewById(R.id.linear_upload_audio);
		textview3 = findViewById(R.id.textview3);
		icon_cancel_audio = findViewById(R.id.icon_cancel_audio);
		imageview6 = findViewById(R.id.imageview6);
		imageview7 = findViewById(R.id.imageview7);
		textview5 = findViewById(R.id.textview5);
		imageview4 = findViewById(R.id.imageview4);
		textview4 = findViewById(R.id.textview4);
		edittext1 = findViewById(R.id.edittext1);
		imageview3 = findViewById(R.id.imageview3);
		linear_button_send = findViewById(R.id.linear_button_send);
		imageview2 = findViewById(R.id.imageview2);
		Authentication = FirebaseAuth.getInstance();
		data = getSharedPreferences("data", Activity.MODE_PRIVATE);
		Dialog = new AlertDialog.Builder(this);
		Recording = SpeechRecognizer.createSpeechRecognizer(this);
		_file_Camera = FileUtil.createNewPictureFile(getApplicationContext());
		Uri _uri_Camera;
		if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
			_uri_Camera = FileProvider.getUriForFile(getApplicationContext(), getApplicationContext().getPackageName() + ".provider", _file_Camera);
		} else {
			_uri_Camera = Uri.fromFile(_file_Camera);
		}
		Camera.putExtra(MediaStore.EXTRA_OUTPUT, _uri_Camera);
		Camera.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
		FilePicker.setType("image/*");
		FilePicker.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		fhoto = getSharedPreferences("fhoto", Activity.MODE_PRIVATE);
		name = getSharedPreferences("name", Activity.MODE_PRIVATE);
		ChatGPT = new RequestNetwork(this);
		Files.setType("*/*");
		Files.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		Archive.setType("*/*");
		Archive.putExtra(Intent.EXTRA_ALLOW_MULTIPLE, true);
		FCM = new RequestNetwork(this);
		fordark = getSharedPreferences("darkmode", Activity.MODE_PRIVATE);
		
		linear_actionbar.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (isGroups) {
					intent.putExtra("chat-key", getIntent().getStringExtra("chat-key"));
					intent.setClass(getApplicationContext(), DetalsActivity.class);
					intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
					startActivity(intent);
				}
			}
		});
		
		icon_finish_room.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (data.getString("chat-new", "").equals("")) {
					finish();
				} else {
					intent.setClass(getApplicationContext(), HomeActivity.class);
					intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
					startActivity(intent);
				}
			}
		});
		
		listview1.setOnItemClickListener(new AdapterView.OnItemClickListener() {
			@Override
			public void onItemClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				if (!data.getString("membros", "").equals("")) {
					if (!listChat.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						Dialog.setTitle("Options");
						Dialog.setMessage("Do you want to start a conversation?".concat(listChat.get((int)_position).get("nome").toString().concat("?")));
						Dialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								if (contas.contains(listChat.get((int)_position).get("uid").toString())) {
									SKUtil.showMessage(getApplicationContext(), "Do you want to start a conversation?");
								} else {
									data.edit().putString("chat-new", "true").commit();
									intent.putExtra("chat-key", listChat.get((int)_position).get("uid").toString().concat(FirebaseAuth.getInstance().getCurrentUser().getUid()));
									intent.setClass(getApplicationContext(), ChatActivity.class);
									intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
									startActivity(intent);
								}
							}
						});
						Dialog.setNegativeButton("Cancel", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								
							}
						});
						Dialog.create().show();
					}
				}
			}
		});
		
		listview1.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
			@Override
			public boolean onItemLongClick(AdapterView<?> _param1, View _param2, int _param3, long _param4) {
				final int _position = _param3;
				Dialog.setTitle("Options ");
				Dialog.setMessage("What do you want to do?");
				Dialog.setPositiveButton("Reply", new DialogInterface.OnClickListener() {
					@Override
					public void onClick(DialogInterface _dialog, int _which) {
						linear_reply_info.setVisibility(View.VISIBLE);
						text_name_reply.setText(listChat.get((int)_position).get("nome").toString());
						if (listChat.get((int)_position).containsKey("msg")) {
							text_msg_reply.setText(listChat.get((int)_position).get("msg").toString());
						} else {
							if (listChat.get((int)_position).containsKey("áudio")) {
								text_msg_reply.setText("Áudio(".concat(listChat.get((int)_position).get("duração").toString().concat(")")));
							} else {
								if (listChat.get((int)_position).containsKey("foto")) {
									text_msg_reply.setText("foto(".concat(listChat.get((int)_position).get("tamanho").toString().concat(")")));
								}
							}
						}
						if (listChat.get((int)_position).containsKey("token")) {
							token = listChat.get((int)_position).get("token").toString();
						}
					}
				});
				if (listChat.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					Dialog.setNegativeButton("Delete", new DialogInterface.OnClickListener() {
						@Override
						public void onClick(DialogInterface _dialog, int _which) {
							listChat.remove((int)(_position));
							map = new HashMap<>();
							map.put("chat", new Gson().toJson(listChat));
							Chat.child(chatKey).updateChildren(map);
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
							SKUtil.showMessage(getApplicationContext(), "Deleted!!");
						}
					});
				} else {
					if (listChat.get((int)_position).containsKey("msg")) {
						Dialog.setNegativeButton("Copy", new DialogInterface.OnClickListener() {
							@Override
							public void onClick(DialogInterface _dialog, int _which) {
								((ClipboardManager) getSystemService(getApplicationContext().CLIPBOARD_SERVICE)).setPrimaryClip(ClipData.newPlainText("clipboard", listChat.get((int)_position).get("msg").toString()));
							}
						});
					}
				}
				Dialog.create().show();
				return true;
			}
		});
		
		icon_cloose_reply.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				text_name_reply.setText("");
				text_msg_reply.setText("");
				linear_reply_info.setVisibility(View.GONE);
			}
		});
		
		linear_cancel_audio.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				try {
					
					
					myAudioRecorder.stop();
					linear_edit_msg.setVisibility(View.VISIBLE);
					linear_send_audio.setVisibility(View.GONE);
					loading.cancel();
				} catch(Exception _e){
				}
			}
		});
		
		linear_upload_audio.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				loading.cancel();
				try {
					
					
					myAudioRecorder.stop();
				} catch(Exception _e){
				}
				try {
					
					myAudioRecorder.release();
					myAudioRecorder = null;
					
				} catch(Exception e) {}
				linear_edit_msg.setVisibility(View.VISIBLE);
				linear_send_audio.setVisibility(View.GONE);
				linear_reply_info.setVisibility(View.GONE);
				Audios.child(String.valueOf((long)(date.getTimeInMillis()))).putFile(Uri.fromFile(new File(Path))).addOnFailureListener(_Audios_failure_listener).addOnProgressListener(_Audios_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
					@Override
					public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
						return Audios.child(String.valueOf((long)(date.getTimeInMillis()))).getDownloadUrl();
					}}).addOnCompleteListener(_Audios_upload_success_listener);
				SKUtil.showMessage(getApplicationContext(), "Sending..");
			}
		});
		
		imageview4.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				SKUtil.showMessage(getApplicationContext(), "Not available");
			}
		});
		
		edittext1.addTextChangedListener(new TextWatcher() {
			@Override
			public void onTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				final String _charSeq = _param1.toString();
				try {
					if (_charSeq.equals("")) {
						imageview2.setImageResource(R.drawable.ic_mic_white);
					} else {
						imageview2.setImageResource(R.drawable.ic_send_white);
					}
					if (Writing) {
						if (data.getString("membros", "").equals("")) {
							map = new HashMap<>();
							if (_charSeq.equals("")) {
								digitando = "";
							} else {
								digitando = "Digitando...";
							}
							map.put("digitando", digitando);
							map.put("membros", data.getString("membros", ""));
							map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
						} else {
							map = new HashMap<>();
							if (_charSeq.equals("")) {
								digitando = "";
							} else {
								digitando = data.getString("nome", "").concat(" typing...");
							}
							map.put("digitando", digitando);
							map.put("membros", data.getString("membros", ""));
							map.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
						}
					}
					Digitando.child(chatKey).updateChildren(map);
				} catch(Exception _e){
				}
			}
			
			@Override
			public void beforeTextChanged(CharSequence _param1, int _param2, int _param3, int _param4) {
				
			}
			
			@Override
			public void afterTextChanged(Editable _param1) {
				
			}
		});
		
		imageview3.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				final com.google.android.material.bottomsheet.BottomSheetDialog bs_base = new com.google.android.material.bottomsheet.BottomSheetDialog(ChatActivity.this);
				
				View layBase = getLayoutInflater().inflate(R.layout.layout_midia_option, null);
				
				bs_base.setContentView(layBase);
				
				
				
				LinearLayout lna1 = (LinearLayout)layBase.findViewById(R.id.linear_open_camera);
				
				LinearLayout lna2 = (LinearLayout)layBase.findViewById(R.id.linear_open_gallery);
				
				LinearLayout lna3 = (LinearLayout)layBase.findViewById(R.id.linear_open_document);
				
				
				
				lna1.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						bs_base.dismiss();
						
						
						startActivityForResult(Camera, REQ_CD_CAMERA);
					} });
				lna2.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						bs_base.dismiss();
						
						
						startActivityForResult(FilePicker, REQ_CD_FILEPICKER);
					} });
				lna3.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						bs_base.dismiss();
						
						
					} });
				bs_base.show();
			}
		});
		
		linear_button_send.setOnClickListener(new View.OnClickListener() {
			@Override
			public void onClick(View _view) {
				if (edittext1.getText().toString().trim().equals("")) {
					date = Calendar.getInstance();
					linear_send_audio.setVisibility(View.VISIBLE);
					linear_edit_msg.setVisibility(View.GONE);
					Path = FileUtil.getExternalStorageDir().concat("/Chat Room/Documents/.Audio Recorder/Send/áudio_recorder_send.mp3");
					myAudioRecorder = new MediaRecorder();
					
					myAudioRecorder.setAudioSource(MediaRecorder.AudioSource.MIC);
					
					myAudioRecorder.setOutputFormat(MediaRecorder.OutputFormat.THREE_GPP);
					
					myAudioRecorder.setAudioEncoder(MediaRecorder.OutputFormat.AMR_NB);
					
					myAudioRecorder.setOutputFile(Path);
					try {
						
						myAudioRecorder.prepare();
						myAudioRecorder.start();
						
					} catch (Exception e) {}
					Duration = 0;
					loading = new TimerTask() {
						@Override
						public void run() {
							runOnUiThread(new Runnable() {
								@Override
								public void run() {
									if ((Duration / 60) > 9) {
										text_min_duration.setText(String.valueOf((long)(Duration / 60)));
									} else {
										text_min_duration.setText("0".concat(String.valueOf((long)(Duration / 60))));
									}
									if ((Duration % 60) > 9) {
										text_seg_durararion.setText(String.valueOf((long)(Duration % 60)));
									} else {
										text_seg_durararion.setText("0".concat(String.valueOf((long)(Duration % 60))));
									}
									text_duration_audio.setText(text_min_duration.getText().toString().concat(":".concat(text_seg_durararion.getText().toString())));
									Duration++;
								}
							});
						}
					};
					_timer.scheduleAtFixedRate(loading, (int)(0), (int)(850));
				} else {
					if (edittext1.getText().toString().trim().length() > 500) {
						SKUtil.showMessage(getApplicationContext(), "Too many characters :(");
					} else {
						chat = new HashMap<>();
						chat.put("nome", data.getString("nome", ""));
						chat.put("foto_perfil", data.getString("foto", ""));
						chat.put("random_color", String.valueOf((long)(random)));
						chat.put("msg", edittext1.getText().toString().trim());
						chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
						chat.put("token", data.getString("token", ""));
						if (!text_name_reply.getText().toString().equals("")) {
							chat.put("autor", text_name_reply.getText().toString());
							chat.put("resposta", text_msg_reply.getText().toString());
							chat.put("dono", dono);
							_Public(token);
						}
						chat.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
						chat.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
						chat.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						chat.put("visto", "false");
						chat.put("ID", Chat.push().getKey());
						listChat.add(chat);
						date = Calendar.getInstance();
						map = new HashMap<>();
						map.put("chat-key", chatKey);
						map.put("msg", edittext1.getText().toString().trim());
						map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
						map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
						map.put("último", data.getString("nome", ""));
						map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
						map.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
						map.put("visto", "false");
						map.put("chat", new Gson().toJson(listChat));
						map.put("tamanho", String.valueOf((long)(listChat.size())));
						map.put("mídia", "");
						map.put("mostrar_eventos", "false");
						Chat.child(chatKey).updateChildren(map);
						_Private(token);
						edittext1.setText("");
						text_name_reply.setText("");
						text_msg_reply.setText("");
						linear_reply_info.setVisibility(View.GONE);
					}
				}
			}
		});
		
		_Contas_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(chatKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""))) {
						if (!_childValue.get("foto").toString().equals("")) {
							Fhoto = _childValue.get("foto").toString();
							Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("foto").toString())).into(imageview1);
						}
						textview1.setText(_childValue.get("nome").toString());
						loading = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										if (_childValue.get("online").toString().equals("Online")) {
											text_online_user.setText("Online");
										} else {
											date = Calendar.getInstance();
											textview4.setText(String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000)))));
											if (Double.parseDouble(textview4.getText().toString()) == 0) {
												text_online_user.setText("Last seen".concat(_childValue.get("hora").toString()));
											} else {
												if (Double.parseDouble(textview4.getText().toString()) < 2) {
													text_online_user.setText("Last seen yesterday".concat(_childValue.get("hora").toString()));
												} else {
													text_online_user.setText("Last seen".concat(_childValue.get("data").toString()));
												}
											}
										}
										Online = text_online_user.getText().toString();
										text_online_user.setVisibility(View.VISIBLE);
									}
								});
							}
						};
						_timer.schedule(loading, (int)(2500));
						if (_childValue.containsKey("token")) {
							token = _childValue.get("token").toString();
						}
						name.edit().putString(chatKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), textview1.getText().toString()).commit();
						fhoto.edit().putString(chatKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""), Fhoto).commit();
					}
					if (data.getString("membros", "").contains(_childValue.get("uid").toString())) {
						if (!data.getString("banidos", "").contains(_childValue.get("uid").toString())) {
							total_membros++;
							text_online_user.setText(String.valueOf((long)(total_membros)).concat("Member"));
							text_online_user.setVisibility(View.VISIBLE);
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(chatKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""))) {
						if (!_childValue.get("foto").toString().equals("")) {
							Fhoto = _childValue.get("foto").toString();
							Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("foto").toString())).into(imageview1);
						}
						textview1.setText(_childValue.get("nome").toString());
						loading = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										if (_childValue.get("online").toString().equals("Online")) {
											text_online_user.setText("Online");
										} else {
											date = Calendar.getInstance();
											textview4.setText(String.valueOf((long)((date.getTimeInMillis() - Double.parseDouble(_childValue.get("tempo").toString())) / (24 * (60 * 60000)))));
											if (Double.parseDouble(textview4.getText().toString()) == 0) {
												text_online_user.setText("Last seen".concat(_childValue.get("hora").toString()));
											} else {
												if (Double.parseDouble(textview4.getText().toString()) < 2) {
													text_online_user.setText("Last seen yesterday".concat(_childValue.get("hora").toString()));
												} else {
													text_online_user.setText("Last seen".concat(_childValue.get("data").toString()));
												}
											}
										}
										Online = text_online_user.getText().toString();
										text_online_user.setVisibility(View.VISIBLE);
									}
								});
							}
						};
						_timer.schedule(loading, (int)(2500));
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Contas.addChildEventListener(_Contas_child_listener);
		
		_Audios_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Audios_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Audios_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				chat = new HashMap<>();
				chat.put("nome", data.getString("nome", ""));
				chat.put("foto_perfil", data.getString("foto", ""));
				chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
				chat.put("áudio", _downloadUrl);
				chat.put("token", String.valueOf((long)(date.getTimeInMillis())));
				chat.put("duração", text_duration_audio.getText().toString());
				if (!text_name_reply.getText().toString().equals("")) {
					chat.put("autor", text_name_reply.getText().toString());
					chat.put("resposta", text_msg_reply.getText().toString());
				}
				chat.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
				chat.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
				chat.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
				chat.put("visto", "false");
				map.put("ID", Chat.push().getKey());
				listChat.add(chat);
				date = Calendar.getInstance();
				map = new HashMap<>();
				map.put("chat-key", chatKey);
				map.put("msg", "Audio (".concat(text_duration_audio.getText().toString().concat(")")));
				map.put("último", data.getString("nome", ""));
				map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
				map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
				map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
				map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
				map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
				map.put("visto", "false");
				map.put("chat", new Gson().toJson(listChat));
				map.put("tamanho", String.valueOf((long)(listChat.size())));
				map.put("mídia", "áudio");
				map.put("mostrar_eventos", "false");
				Chat.child(chatKey).updateChildren(map);
				text_name_reply.setText("");
				text_msg_reply.setText("");
			}
		};
		
		_Audios_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				
			}
		};
		
		_Audios_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				
			}
		};
		
		_Audios_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				
			}
		};
		
		_Fotos_upload_progress_listener = new OnProgressListener<UploadTask.TaskSnapshot>() {
			@Override
			public void onProgress(UploadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_download_progress_listener = new OnProgressListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onProgress(FileDownloadTask.TaskSnapshot _param1) {
				double _progressValue = (100.0 * _param1.getBytesTransferred()) / _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_upload_success_listener = new OnCompleteListener<Uri>() {
			@Override
			public void onComplete(Task<Uri> _param1) {
				final String _downloadUrl = _param1.getResult().toString();
				date = Calendar.getInstance();
				chat = new HashMap<>();
				chat.put("nome", data.getString("nome", ""));
				chat.put("foto_perfil", data.getString("foto", ""));
				chat.put("uid", FirebaseAuth.getInstance().getCurrentUser().getUid());
				chat.put("foto", _downloadUrl);
				chat.put("token", String.valueOf((long)(date.getTimeInMillis())));
				chat.put("tamanho", text_file_size.getText().toString());
				if (!Description.equals("")) {
					chat.put("descrição", Description);
				}
				chat.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
				chat.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
				chat.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
				chat.put("visto", "false");
				chat.put("ID", Chat.push().getKey());
				listChat.add(chat);
				map = new HashMap<>();
				map.put("chat-key", chatKey);
				map.put("msg", "Foto");
				map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
				map.put("duração", String.valueOf((long)(date.getTimeInMillis())));
				map.put("recente", FirebaseAuth.getInstance().getCurrentUser().getUid());
				map.put("último", data.getString("nome", ""));
				map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
				map.put("hora", new SimpleDateFormat("hh").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
				map.put("visto", "false");
				map.put("chat", new Gson().toJson(listChat));
				map.put("tamanho", String.valueOf((long)(listChat.size())));
				map.put("mídia", "foto");
				map.put("mostrar_eventos", "false");
				Chat.child(chatKey).updateChildren(map);
				text_name_reply.setText("");
				text_msg_reply.setText("");
			}
		};
		
		_Fotos_download_success_listener = new OnSuccessListener<FileDownloadTask.TaskSnapshot>() {
			@Override
			public void onSuccess(FileDownloadTask.TaskSnapshot _param1) {
				final long _totalByteCount = _param1.getTotalByteCount();
				
			}
		};
		
		_Fotos_delete_success_listener = new OnSuccessListener() {
			@Override
			public void onSuccess(Object _param1) {
				
			}
		};
		
		_Fotos_failure_listener = new OnFailureListener() {
			@Override
			public void onFailure(Exception _param1) {
				final String _message = _param1.getMessage();
				
			}
		};
		
		_Chat_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(chatKey)) {
						if (!_childValue.get("chat").toString().equals("")) {
							listChat = new Gson().fromJson(_childValue.get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
							listview1.setAdapter(new Listview1Adapter(listChat));
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
						}
						if (!_childValue.get("recente").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (_childValue.get("visto").toString().equals("false")) {
								map = new HashMap<>();
								map.put("visto", "true");
								Chat.child(_childKey).updateChildren(map);
							}
						}
						data.edit().putString("recente", _childValue.get("recente").toString()).commit();
						data.edit().putString("visto", _childValue.get("visto").toString()).commit();
						Writing = true;
						_Update();
						if (_childValue.containsKey("nome")) {
							textview1.setText(_childValue.get("nome").toString());
							if (_childValue.containsKey("banidos")) {
								data.edit().putString("banidos", _childValue.get("banidos").toString()).commit();
								if (_childValue.get("banidos").toString().contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
									linear_erro_message.setVisibility(View.VISIBLE);
									linear_edit_msg.setVisibility(View.GONE);
									linear_send_audio.setVisibility(View.GONE);
								}
							}
							data.edit().putString("admin", _childValue.get("administradores").toString()).commit();
							if (!_childValue.get("imagem").toString().equals("")) {
								Glide.with(getApplicationContext()).load(Uri.parse(_childValue.get("imagem").toString())).into(imageview1);
							}
							isGroups = true;
						}
					}
					if (_childKey.contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						contas.add(_childKey.replace(FirebaseAuth.getInstance().getCurrentUser().getUid(), ""));
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(chatKey)) {
						if (!_childValue.get("chat").toString().equals("")) {
							listChat = new Gson().fromJson(_childValue.get("chat").toString(), new TypeToken<ArrayList<HashMap<String, Object>>>(){}.getType());
							listview1.setAdapter(new Listview1Adapter(listChat));
							((BaseAdapter)listview1.getAdapter()).notifyDataSetChanged();
						}
						data.edit().putString("recente", _childValue.get("recente").toString()).commit();
						data.edit().putString("visto", _childValue.get("visto").toString()).commit();
						if (!_childValue.get("recente").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							limited = 0;
						}
						if (_childValue.containsKey("dono")) {
							if (_childValue.get("dono").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
								SKUtil.showMessage(getApplicationContext(), "You have been marked");
							}
						}
						if (Updated) {
							data.edit().putString(chatKey, String.valueOf((long)(listChat.size()))).commit();
							_Update();
						}
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Chat.addChildEventListener(_Chat_child_listener);
		
		_Digitando_child_listener = new ChildEventListener() {
			@Override
			public void onChildAdded(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onChildChanged(DataSnapshot _param1, String _param2) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				try {
					if (_childKey.equals(chatKey)) {
						if (!_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (_childValue.get("digitando").toString().equals("")) {
								text_online_user.setText(Online);
							} else {
								text_online_user.setText(_childValue.get("digitando").toString());
							}
						}
						if (_childValue.containsKey("membros")) {
							if (_childValue.get("membros").toString().contains(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
								if (!_childValue.get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
									if (_childValue.get("digitando").toString().equals("")) {
										text_online_user.setText(membros);
									} else {
										text_online_user.setText(_childValue.get("digitando").toString());
									}
								}
							}
						}
						loading = new TimerTask() {
							@Override
							public void run() {
								runOnUiThread(new Runnable() {
									@Override
									public void run() {
										text_online_user.setVisibility(View.VISIBLE);
									}
								});
							}
						};
						_timer.schedule(loading, (int)(2500));
					}
				} catch(Exception _e){
				}
			}
			
			@Override
			public void onChildMoved(DataSnapshot _param1, String _param2) {
				
			}
			
			@Override
			public void onChildRemoved(DataSnapshot _param1) {
				GenericTypeIndicator<HashMap<String, Object>> _ind = new GenericTypeIndicator<HashMap<String, Object>>() {};
				final String _childKey = _param1.getKey();
				final HashMap<String, Object> _childValue = _param1.getValue(_ind);
				
			}
			
			@Override
			public void onCancelled(DatabaseError _param1) {
				final int _errorCode = _param1.getCode();
				final String _errorMessage = _param1.getMessage();
				
			}
		};
		Digitando.addChildEventListener(_Digitando_child_listener);
		
		_ChatGPT_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		_FCM_request_listener = new RequestNetwork.RequestListener() {
			@Override
			public void onResponse(String _param1, String _param2, HashMap<String, Object> _param3) {
				final String _tag = _param1;
				final String _response = _param2;
				final HashMap<String, Object> _responseHeaders = _param3;
				
			}
			
			@Override
			public void onErrorResponse(String _param1, String _param2) {
				final String _tag = _param1;
				final String _message = _param2;
				
			}
		};
		
		Authentication_updateEmailListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_updatePasswordListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_emailVerificationSentListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_deleteUserListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_phoneAuthListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		Authentication_updateProfileListener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		Authentication_googleSignInListener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> task) {
				final boolean _success = task.isSuccessful();
				final String _errorMessage = task.getException() != null ? task.getException().getMessage() : "";
				
			}
		};
		
		_Authentication_create_user_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Authentication_sign_in_listener = new OnCompleteListener<AuthResult>() {
			@Override
			public void onComplete(Task<AuthResult> _param1) {
				final boolean _success = _param1.isSuccessful();
				final String _errorMessage = _param1.getException() != null ? _param1.getException().getMessage() : "";
				
			}
		};
		
		_Authentication_reset_password_listener = new OnCompleteListener<Void>() {
			@Override
			public void onComplete(Task<Void> _param1) {
				final boolean _success = _param1.isSuccessful();
				
			}
		};
	}
	
	private void initializeLogic() {
		chatKey = getIntent().getStringExtra("chat-key");
		random = SKUtil.getRandom((int)(1), (int)(10));
		linear_reply_info.setVisibility(View.GONE);
		linear_send_audio.setVisibility(View.GONE);
		text_min_duration.setVisibility(View.GONE);
		text_seg_durararion.setVisibility(View.GONE);
		text_file_size.setVisibility(View.GONE);
		text_online_user.setVisibility(View.GONE);
		linear_erro_message.setVisibility(View.GONE);
		linear_actionbar.setElevation(10f);
		android.graphics.drawable.GradientDrawable IABHDBA = new android.graphics.drawable.GradientDrawable();
		IABHDBA.setColor(Color.parseColor("#ffffff"));
		IABHDBA.setCornerRadius(100f);
		imageview1.setClipToOutline(true);
		imageview1.setBackground(IABHDBA);
		
		android.graphics.drawable.GradientDrawable BGFEGGC = new android.graphics.drawable.GradientDrawable();
		BGFEGGC.setColor(Color.parseColor("#FF4FC3F7"));
		BGFEGGC.setCornerRadius(100);
		linear_button_send.setBackground(BGFEGGC);
		linear_upload_audio.setBackground(BGFEGGC);
		
		android.graphics.drawable.GradientDrawable BIFIDHJ = new android.graphics.drawable.GradientDrawable();
		BIFIDHJ.setColor(Color.parseColor("#FFFFFFFF"));
		BIFIDHJ.setCornerRadius(10);
		linear_send_msg.setBackground(BIFIDHJ);
		if(Build.VERSION.SDK_INT >= 21) { linear_send_msg.setElevation(6f); }
		
		android.graphics.drawable.GradientDrawable EBAECBA = new android.graphics.drawable.GradientDrawable();
		EBAECBA.setColor(Color.parseColor("#FF4FC3F7"));
		EBAECBA.setCornerRadii(new float[] { 10, 10, 0, 0, 0, 0, 10, 10 });
		linear_border_send.setBackground(EBAECBA);
		
		android.graphics.drawable.GradientDrawable EFJGFFJ = new android.graphics.drawable.GradientDrawable();
		EFJGFFJ.setColor(Color.parseColor("#FFF5F5F5"));
		EFJGFFJ.setCornerRadius(10);
		linear_reply_info.setBackground(EFJGFFJ);
		if(Build.VERSION.SDK_INT >= 21) { linear_reply_info.setElevation(1f); }
		listview1.setTranscriptMode(ListView.TRANSCRIPT_MODE_ALWAYS_SCROLL); listview1.setStackFromBottom(true);
		FileUtil.makeDir(FileUtil.getExternalStorageDir().concat("/Chat Room/Documents/.Audio Recorder/Send/"));
	}
	private ProgressDialog prog;
	{
	}
	
	private MediaRecorder myAudioRecorder;
	
	private void fo4o() {
	}
	
	@Override
	protected void onActivityResult(int _requestCode, int _resultCode, Intent _data) {
		super.onActivityResult(_requestCode, _resultCode, _data);
		
		switch (_requestCode) {
			case REQ_CD_CAMERA:
			if (_resultCode == Activity.RESULT_OK) {
				String _filePath = _file_Camera.getAbsolutePath();
				
				Path = _filePath;
				Size = FileUtil.getFileLength(_filePath);
				android.app.ActivityManager.MemoryInfo mi = new android.app.ActivityManager.MemoryInfo();
				ActivityManager activityManager = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
				activityManager.getMemoryInfo(mi);
				long availableMegs = mi.availMem / 1048576L;
				
				
				final String[] units = new String[] { "B", "KB", "MB", "GB", "TB" };
				
				int digitGroups = (int) (Math.log10(Size)/Math.log10(1024));
				
				
				text_file_size.setText(new DecimalFormat("#,##0.#").format(Size/Math.pow(1024, digitGroups)) + " " + units[digitGroups]);
				
				
				final AlertDialog dialog = new AlertDialog.Builder(ChatActivity.this).create();
				LayoutInflater inflater = getLayoutInflater();
				
				View convertView = (View) inflater.inflate(R.layout.layout_fhoto_preview, null);
				dialog.setView(convertView);
				
				ImageView img1 = (ImageView) convertView.findViewById(R.id.imageview1);
				
				img1.setImageBitmap(FileUtil.decodeSampleBitmapFromPath(Path, 1024, 1024));
				
				LinearLayout edittext = 
				(LinearLayout)
				convertView.findViewById(R.id.linear2);
				
				
				Button btn1 = (Button) convertView.findViewById(R.id.button1);//on custome_dialog
				
				
				final EditText myedit = new EditText(ChatActivity.this); myedit.setHint("Write something here (Optional)"); myedit.setLayoutParams(new LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT)); edittext.addView(myedit);
				
				btn1.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						
						Description = myedit.getText().toString().trim();
						Fotos.child(String.valueOf((long)(date.getTimeInMillis()))).putFile(Uri.fromFile(new File(Path))).addOnFailureListener(_Fotos_failure_listener).addOnProgressListener(_Fotos_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
							@Override
							public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
								return Fotos.child(String.valueOf((long)(date.getTimeInMillis()))).getDownloadUrl();
							}}).addOnCompleteListener(_Fotos_upload_success_listener);
						dialog.dismiss();
					}
					
				});
				dialog.show();
			}
			else {
				
			}
			break;
			
			case REQ_CD_FILEPICKER:
			if (_resultCode == Activity.RESULT_OK) {
				ArrayList<String> _filePath = new ArrayList<>();
				if (_data != null) {
					if (_data.getClipData() != null) {
						for (int _index = 0; _index < _data.getClipData().getItemCount(); _index++) {
							ClipData.Item _item = _data.getClipData().getItemAt(_index);
							_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _item.getUri()));
						}
					}
					else {
						_filePath.add(FileUtil.convertUriToFilePath(getApplicationContext(), _data.getData()));
					}
				}
				Path = _filePath.get((int)(0));
				Size = FileUtil.getFileLength(_filePath.get((int)(0)));
				if (Path.endsWith(".png")) {
					format = ".png";
				}
				if (Path.endsWith(".jpg")) {
					format = ".jpg";
				}
				if (Path.endsWith(".gif")) {
					format = ".gif";
				}
				android.app.ActivityManager.MemoryInfo mi = new android.app.ActivityManager.MemoryInfo();
				ActivityManager activityManager = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
				activityManager.getMemoryInfo(mi);
				long availableMegs = mi.availMem / 1048576L;
				
				
				final String[] units = new String[] { "B", "KB", "MB", "GB", "TB" };
				
				int digitGroups = (int) (Math.log10(Size)/Math.log10(1024));
				
				
				text_file_size.setText(new DecimalFormat("#,##0.#").format(Size/Math.pow(1024, digitGroups)) + " " + units[digitGroups]);
				
				
				final AlertDialog dialog = new AlertDialog.Builder(ChatActivity.this).create();
				LayoutInflater inflater = getLayoutInflater();
				
				View convertView = (View) inflater.inflate(R.layout.layout_fhoto_preview, null);
				dialog.setView(convertView);
				
				ImageView img1 = (ImageView) convertView.findViewById(R.id.imageview1);
				
				img1.setImageBitmap(FileUtil.decodeSampleBitmapFromPath(Path, 1024, 1024));
				
				LinearLayout edittext = 
				(LinearLayout)
				convertView.findViewById(R.id.linear2);
				
				
				Button btn1 = (Button) convertView.findViewById(R.id.button1);//on custome_dialog
				
				
				final EditText myedit = new EditText(ChatActivity.this); myedit.setHint("Write something here (Optional)"); myedit.setLayoutParams(new LinearLayout.LayoutParams(android.widget.LinearLayout.LayoutParams.MATCH_PARENT, android.widget.LinearLayout.LayoutParams.WRAP_CONTENT)); edittext.addView(myedit);
				
				btn1.setOnClickListener(new View.OnClickListener() {
					public void onClick(View v) {
						
						Description = myedit.getText().toString().trim();
						Fotos.child(String.valueOf((long)(date.getTimeInMillis())).concat(format)).putFile(Uri.fromFile(new File(Path))).addOnFailureListener(_Fotos_failure_listener).addOnProgressListener(_Fotos_upload_progress_listener).continueWithTask(new Continuation<UploadTask.TaskSnapshot, Task<Uri>>() {
							@Override
							public Task<Uri> then(Task<UploadTask.TaskSnapshot> task) throws Exception {
								return Fotos.child(String.valueOf((long)(date.getTimeInMillis())).concat(format)).getDownloadUrl();
							}}).addOnCompleteListener(_Fotos_upload_success_listener);
						dialog.dismiss();
					}
					
				});
				dialog.show();
			}
			else {
				
			}
			break;
			default:
			break;
		}
	}
	
	@Override
	public void onBackPressed() {
		if (data.getString("chat-new", "").equals("")) {
			finish();
		} else {
			intent.setClass(getApplicationContext(), HomeActivity.class);
			intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
			startActivity(intent);
		}
		_Update();
	}
	
	@Override
	public void onStart() {
		super.onStart();
		_Update();
		loading = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						map = new HashMap<>();
						map.put("online", "Online");
						map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
						map.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
						map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
						Updated = true;
					}
				});
			}
		};
		_timer.schedule(loading, (int)(1000));
		if (fordark.getString("darkmode", "").equals("true")) {
			dark = true;
			Dialog = new
			AlertDialog.Builder(ChatActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_DARK);
			getWindow().setStatusBarColor(0xFF212121);
			linear_erro_message.setBackgroundColor(0xFF1A1A1A);
			linear_background.setBackgroundResource(R.drawable.back_dark);
			linear_actionbar.setBackgroundColor(0xFF212121);
			linear_reply_info.setBackgroundColor(0xFF212121);
			linear_send_msg.setBackgroundColor(0xFF1A1A1A);
			text_min_duration.setTextColor(0xFFFFFFFF);
			text_seg_durararion.setTextColor(0xFFFFFFFF);
			text_duration_audio.setTextColor(0xFFEEEEEE);
			text_online_user.setTextColor(0xFFFFFFFF);
			text_name_reply.setTextColor(0xFFFFFFFF);
			textview3.setTextColor(0xFFEEEEEE);
			textview5.setTextColor(0xFFEEEEEE);
			textview4.setTextColor(0xFFEEEEEE);
			edittext1.setTextColor(0xFFEEEEEE);
		} else {
			fordark.edit().putString("darkmode", "false").commit();
			dark = false;
			Dialog = new
			AlertDialog.Builder(ChatActivity.this,AlertDialog.THEME_DEVICE_DEFAULT_LIGHT);
			getWindow().setStatusBarColor(0xFF5294C3);
			linear_send_msg.setBackgroundColor(0xFFFFFFFF);
			linear_background.setBackgroundResource(R.drawable.backgraund_chat);
			linear_actionbar.setBackgroundColor(0xFF5294C3);
			linear_reply_info.setBackgroundColor(0xFFEEEEEE);
			text_min_duration.setTextColor(0xFF000000);
			text_seg_durararion.setTextColor(0xFF000000);
			text_name_reply.setTextColor(0xFF000000);
			text_duration_audio.setTextColor(0xFF212121);
			text_online_user.setTextColor(0xFF000000);
			textview3.setTextColor(0xFF212121);
			textview5.setTextColor(0xFF212121);
			textview4.setTextColor(0xFF212121);
			edittext1.setTextColor(0xFF212121);
		}
	}
	
	@Override
	public void onStop() {
		super.onStop();
		_Update();
		if (Writing) {
			map = new HashMap<>();
			map.put("digitando", "");
			Digitando.child(chatKey).updateChildren(map);
		}
		loading = new TimerTask() {
			@Override
			public void run() {
				runOnUiThread(new Runnable() {
					@Override
					public void run() {
						map = new HashMap<>();
						map.put("online", "Offline");
						map.put("data", new SimpleDateFormat("dd").format(date.getTime()).concat("/".concat(new SimpleDateFormat("MM").format(date.getTime()).concat("/".concat(new SimpleDateFormat("yyyy").format(date.getTime()))))));
						map.put("hora", new SimpleDateFormat("HH").format(date.getTime()).concat(":".concat(new SimpleDateFormat("mm").format(date.getTime()))));
						map.put("tempo", String.valueOf((long)(date.getTimeInMillis())));
						Contas.child(FirebaseAuth.getInstance().getCurrentUser().getUid()).updateChildren(map);
						Updated = false;
					}
				});
			}
		};
		_timer.schedule(loading, (int)(1000));
		data.edit().putString(chatKey, String.valueOf((long)(listChat.size()))).commit();
	}
	
	@Override
	protected void onPostCreate(Bundle _savedInstanceState) {
		super.onPostCreate(_savedInstanceState);
		_Update();
	}
	
	@Override
	public void onResume() {
		super.onResume();
		_Update();
	}
	
	@Override
	public void onPause() {
		super.onPause();
		_Update();
	}
	
	@Override
	public void onDestroy() {
		super.onDestroy();
		
	}
	public void _ProgresbarShow(final String _title) {
		prog = new ProgressDialog(ChatActivity.this);
		prog.setMax(100);
		prog.setMessage(_title);
		prog.setIndeterminate(true);
		prog.setCancelable(false);
		prog.show();
	}
	
	
	public void _ProgresbarDimiss() {
		if(prog != null)
		{
			prog.dismiss();
		}
	}
	
	
	public void _AudioPlayer(final double _Position, final ImageView _pause, final SeekBar _duration, final ArrayList<HashMap<String, Object>> _listMap) {
		Path = FileUtil.getExternalStorageDir().concat("/Chat Room/Documents/.Audio Recorder/".concat(_listMap.get((int)_Position).get("token").toString().concat(".mp3")));
		mediaPlayer = new MediaPlayer();
		try {
			mediaPlayer.setDataSource(Path);
			mediaPlayer.prepare();
			mediaPlayer.start();
			_duration.setMax((int)mediaPlayer.getDuration());
			try {
				loading.cancel();
			} catch(Exception e) {}
			try {
				loading.cancel();
			} catch(Exception e) {}
			loading = new TimerTask() {
				@Override
				public void run() {
					runOnUiThread(new Runnable() {
						@Override
						public void run() {
							_duration.setProgress((int)mediaPlayer.getCurrentPosition());
						}
					});
				}
			};
			_timer.scheduleAtFixedRate(loading, (int)(0), (int)(750));
		} catch(Exception e) {}
		_duration.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
			@Override
			public void onProgressChanged (SeekBar _param1, int _param2, boolean _param3) {
				final int _progressValue = _param2;
				
			}
			
			@Override
			public void onStartTrackingTouch(SeekBar _param1) {
				
			}
			
			@Override
			public void onStopTrackingTouch(SeekBar _param2) {
				
				try {
					if (!mediaPlayer.isPlaying()) {
						mediaPlayer.start();
					}
					mediaPlayer.seekTo((int)(_duration.getProgress()));
				} catch(Exception e) {}
			}
		});
		_pause.setImageResource(R.drawable.ic_pause_circle_outline_grey);
		mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() {
			public void onCompletion(MediaPlayer mp) {
				_pause.setImageResource(R.drawable.ic_play_circle_outline_grey);
			}
		});
	}
	
	
	public void _Update() {
		try {
			if (!data.getString("recente", "").equals("")) {
				Position = 0;
				for(int _repeat56 = 0; _repeat56 < (int)(listChat.size()); _repeat56++) {
					if (listChat.get((int)Position).get("visto").toString().equals("false")) {
						if (!listChat.get((int)Position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
							if (!data.getString("recente", "").equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
								if (data.getString("visto", "").equals("false")) {
									listChat.get((int)Position).put("visto", "true");
									map = new HashMap<>();
									map.put("visto", "true");
									map.put("chat", new Gson().toJson(listChat));
									Chat.child(chatKey).updateChildren(map);
								}
							}
						}
					}
					Position++;
				}
			}
		} catch(Exception _e){
		}
	}
	
	
	public void _CircleImage(final ImageView _image) {
		android.graphics.drawable.GradientDrawable HCFGEFG = new android.graphics.drawable.GradientDrawable();
		HCFGEFG.setColor(Color.parseColor("#FFFFFFFF"));
		HCFGEFG.setCornerRadius(100f);
		_image.setClipToOutline(true);
		_image.setBackground(HCFGEFG);
		if(Build.VERSION.SDK_INT >= 21) { _image.setElevation(1f); }
	}
	
	
	public void _RandomColor(final TextView _textColor) {
		random = SKUtil.getRandom((int)(1), (int)(10));
	}
	
	
	public void _Private(final String _token) {
		limited++;
		if (!_token.equals("")) {
			if (!text_online_user.getText().toString().equals("Online")) {
				if (!(limited > 3)) {
					if (!isGroups) {
						fcm = new HashMap<>();
						fcm.put("title", data.getString("nome", ""));
						fcm.put("body", edittext1.getText().toString());
						fcm.put("token", _token);
						fcm.put("topic", "null");
						FCM.setParams(fcm, RequestNetworkController.REQUEST_BODY);
						FCM.startRequestNetwork(RequestNetworkController.POST, "https://fcm.googleapis.com/fcm/send", "", _FCM_request_listener);
					}
				}
			}
		}
	}
	
	
	public void _Public(final String _token) {
		// FCM Bildirim Gönderme - HASHMAP ile
		limited++;
		if (!_token.equals("") && !text_online_user.getText().toString().equals("Online")) {
			if (isGroups) {
				if (!_token.equals(data.getString("token", ""))) {
					
					// HASHMAP kullan (String yerine)
					HashMap<String, Object> notification = new HashMap<>();
					notification.put("title", textview1.getText().toString());
					notification.put("body", data.getString("nome", "").concat(": ").concat(edittext1.getText().toString()));
					notification.put("sound", "default");
					
					HashMap<String, Object> fcmBody = new HashMap<>();
					fcmBody.put("to", _token);
					fcmBody.put("notification", notification);
					
					// HEADERS
					HashMap<String, Object> headers = new HashMap<>();
                                  // FCM authorization must be handled by a secure backend.
					headers.put("Content-Type", "application/json");
					
					// İSTEĞİ GÖNDER - Artık HashMap kullanıyoruz
					FCM.setParams(fcmBody, RequestNetworkController.REQUEST_BODY);
					FCM.setHeaders(headers);
					FCM.startRequestNetwork(RequestNetworkController.POST, "https://fcm.googleapis.com/fcm/send", "", _FCM_request_listener);
					
					Log.d("FCM_SEND", "Bildirim gönderildi: " + _token);
				}
			}
		}
	}
	
	public class Listview1Adapter extends BaseAdapter {
		
		ArrayList<HashMap<String, Object>> _data;
		
		public Listview1Adapter(ArrayList<HashMap<String, Object>> _arr) {
			_data = _arr;
		}
		
		@Override
		public int getCount() {
			return _data.size();
		}
		
		@Override
		public HashMap<String, Object> getItem(int _index) {
			return _data.get(_index);
		}
		
		@Override
		public long getItemId(int _index) {
			return _index;
		}
		
		@Override
		public View getView(final int _position, View _v, ViewGroup _container) {
			LayoutInflater _inflater = getLayoutInflater();
			View _view = _v;
			if (_view == null) {
				_view = _inflater.inflate(R.layout.layout_chat_room, null);
			}
			
			final LinearLayout linear1 = _view.findViewById(R.id.linear1);
			final LinearLayout linear_show_event = _view.findViewById(R.id.linear_show_event);
			final LinearLayout linear12 = _view.findViewById(R.id.linear12);
			final LinearLayout linear_ballon = _view.findViewById(R.id.linear_ballon);
			final TextView textview1 = _view.findViewById(R.id.textview1);
			final LinearLayout linear_reply = _view.findViewById(R.id.linear_reply);
			final ImageView fhoto = _view.findViewById(R.id.fhoto);
			final TextView text_description_img = _view.findViewById(R.id.text_description_img);
			final LinearLayout linear_audio = _view.findViewById(R.id.linear_audio);
			final LinearLayout linear_info_checked = _view.findViewById(R.id.linear_info_checked);
			final LinearLayout linear_border = _view.findViewById(R.id.linear_border);
			final ImageView image_reply_message = _view.findViewById(R.id.image_reply_message);
			final LinearLayout linear3 = _view.findViewById(R.id.linear3);
			final TextView text_name_reply = _view.findViewById(R.id.text_name_reply);
			final TextView text_expanded = _view.findViewById(R.id.text_expanded);
			final LinearLayout linear_expanded = _view.findViewById(R.id.linear_expanded);
			final TextView text_expandable = _view.findViewById(R.id.text_expandable);
			final TextView text_msg_reply = _view.findViewById(R.id.text_msg_reply);
			final ImageView imageview1 = _view.findViewById(R.id.imageview1);
			final LinearLayout linear8 = _view.findViewById(R.id.linear8);
			final SeekBar seekbar1 = _view.findViewById(R.id.seekbar1);
			final LinearLayout linear11 = _view.findViewById(R.id.linear11);
			final TextView text_audio_duration = _view.findViewById(R.id.text_audio_duration);
			final ImageView icon_check_msg_audio = _view.findViewById(R.id.icon_check_msg_audio);
			final TextView text_watch_msg_audio = _view.findViewById(R.id.text_watch_msg_audio);
			final TextView text_msg_chat = _view.findViewById(R.id.text_msg_chat);
			final LinearLayout linear14 = _view.findViewById(R.id.linear14);
			final ImageView icon_check_msg = _view.findViewById(R.id.icon_check_msg);
			final TextView text_watch_msg = _view.findViewById(R.id.text_watch_msg);
			final TextView text_event_chat = _view.findViewById(R.id.text_event_chat);
			
			text_expandable.setVisibility(View.INVISIBLE);
			icon_check_msg.setImageResource(R.drawable.icon_checked_false);
			icon_check_msg_audio.setImageResource(R.drawable.icon_checked_false);
			icon_check_msg_audio.setVisibility(View.GONE);
			icon_check_msg.setVisibility(View.GONE);
			fhoto.setVisibility(View.GONE);
			textview1.setVisibility(View.GONE);
			image_reply_message.setVisibility(View.GONE);
			try {
				if (_data.get((int)_position).containsKey("eventos")) {
					if (_data.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
						text_event_chat.setText("You: ".concat(_data.get((int)_position).get("eventos").toString()));
					} else {
						text_event_chat.setText(_data.get((int)_position).get("nome").toString().concat(_data.get((int)_position).get("eventos").toString()));
					}
					linear_show_event.setVisibility(View.VISIBLE);
					linear1.setVisibility(View.GONE);
					linear_show_event.setBackground(new GradientDrawable() { public GradientDrawable getIns(int a, int b) { this.setCornerRadius(a); this.setColor(b); return this; } }.getIns((int)100, 0xCC000000));
				} else {
					linear_show_event.setVisibility(View.GONE);
					linear1.setVisibility(View.VISIBLE);
				}
				if (_data.get((int)_position).containsKey("msg")) {
					text_msg_chat.setText(_data.get((int)_position).get("msg").toString());
					text_msg_chat.setVisibility(View.VISIBLE);
				} else {
					text_msg_chat.setVisibility(View.GONE);
				}
				if (_data.get((int)_position).get("uid").toString().equals(FirebaseAuth.getInstance().getCurrentUser().getUid())) {
					linear1.setGravity(Gravity.RIGHT);
					android.graphics.drawable.GradientDrawable IHDIAFH = new android.graphics.drawable.GradientDrawable();
					IHDIAFH.setColor(Color.parseColor("#7EC45B"));
					IHDIAFH.setCornerRadii(new float[] { 10, 10, 0, 0, 0, 0, 10, 10 });
					linear_border.setBackground(IHDIAFH);
					
					linear_reply.setBackgroundColor(0x00EEEEEE);
					linear_ballon.setBackgroundDrawable(getResources().getDrawable(R.drawable.bg));
					icon_check_msg_audio.setVisibility(View.VISIBLE);
					icon_check_msg.setVisibility(View.VISIBLE);
				} else {
					linear1.setGravity(Gravity.LEFT);
					android.graphics.drawable.GradientDrawable IHDIAFH = new android.graphics.drawable.GradientDrawable();
					IHDIAFH.setColor(Color.parseColor("#62B0E9"));
					IHDIAFH.setCornerRadii(new float[] { 10, 10, 0, 0, 0, 0, 10, 10 });
					linear_border.setBackground(IHDIAFH);
					
					linear_reply.setBackgroundColor(0x00BDBDBD);
					linear_ballon.setBackgroundDrawable(getResources().getDrawable(R.drawable.bgL));
					icon_check_msg_audio.setVisibility(View.GONE);
					icon_check_msg.setVisibility(View.GONE);
					if (!data.getString("membros", "").equals("")) {
						textview1.setText(_data.get((int)_position).get("nome").toString());
						textview1.setVisibility(View.VISIBLE);
					}
				}
				if (_data.get((int)_position).containsKey("autor")) {
					text_name_reply.setText(_data.get((int)_position).get("autor").toString());
					if (_data.get((int)_position).get("resposta").toString().length() < 20) {
						text_expandable.setText(_data.get((int)_position).get("msg").toString().concat("                               "));
					} else {
						text_expandable.setText(_data.get((int)_position).get("msg").toString().concat("      "));
					}
					text_msg_reply.setText(_data.get((int)_position).get("resposta").toString());
					if (_data.get((int)_position).containsKey("msg")) {
						linear_expanded.setVisibility(View.GONE);
					}
					if (_data.get((int)_position).containsKey("resposta_imagem")) {
						Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("resposta_imagem").toString())).into(image_reply_message);
						image_reply_message.setVisibility(View.VISIBLE);
					}
					linear_reply.setVisibility(View.VISIBLE);
				} else {
					linear_reply.setVisibility(View.GONE);
				}
				if (_data.get((int)_position).containsKey("foto")) {
					Glide.with(getApplicationContext()).load(Uri.parse(_data.get((int)_position).get("foto").toString())).into(fhoto);
					fhoto.setVisibility(View.VISIBLE);
					if (_data.get((int)_position).containsKey("descrição")) {
						text_description_img.setText(_data.get((int)_position).get("descrição").toString());
						text_description_img.setVisibility(View.VISIBLE);
					} else {
						text_description_img.setVisibility(View.GONE);
					}
				} else {
					text_description_img.setVisibility(View.GONE);
					fhoto.setVisibility(View.GONE);
				}
				if (_data.get((int)_position).containsKey("áudio")) {
					text_audio_duration.setText(_data.get((int)_position).get("duração").toString());
					linear_expanded.setVisibility(View.VISIBLE);
					linear_info_checked.setVisibility(View.GONE);
					linear_audio.setVisibility(View.VISIBLE);
				} else {
					linear_info_checked.setVisibility(View.VISIBLE);
					linear_audio.setVisibility(View.GONE);
				}
				if (_data.get((int)_position).containsKey("hora")) {
					text_watch_msg_audio.setText(_data.get((int)_position).get("hora").toString());
					text_watch_msg.setText(_data.get((int)_position).get("hora").toString());
				}
				if (_data.get((int)_position).get("visto").toString().equals("true")) {
					icon_check_msg_audio.setImageResource(R.drawable.icon_checked_true);
					icon_check_msg.setImageResource(R.drawable.icon_checked_true);
				} else {
					icon_check_msg_audio.setImageResource(R.drawable.icon_checked_false);
					icon_check_msg.setImageResource(R.drawable.icon_checked_false);
				}
				linear_audio.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						if (FileUtil.isExistFile(FileUtil.getExternalStorageDir().concat("/Chat Room/Documents/.Audio Recorder/".concat(_data.get((int)_position).get("token").toString().concat(".mp3"))))) {
							_AudioPlayer(_position, imageview1, seekbar1, listChat);
						} else {
							_firebase_storage.getReferenceFromUrl(_data.get((int)_position).get("áudio").toString()).getFile(new File(FileUtil.getExternalStorageDir().concat("/Chat Room/Documents/.Audio Recorder/".concat(_data.get((int)_position).get("token").toString().concat(".mp3"))))).addOnSuccessListener(_Audios_download_success_listener).addOnFailureListener(_Audios_failure_listener).addOnProgressListener(_Audios_download_progress_listener);
							SKUtil.showMessage(getApplicationContext(), "Loading...");
						}
					}
				});
				fhoto.setOnClickListener(new View.OnClickListener() {
					@Override
					public void onClick(View _view) {
						intent.putExtra("foto", _data.get((int)_position).get("foto").toString());
						intent.putExtra("nome", _data.get((int)_position).get("nome").toString());
						if (_data.get((int)_position).containsKey("descrição")) {
							intent.putExtra("descrição", _data.get((int)_position).get("descrição").toString());
						} else {
							intent.putExtra("descrição", "");
						}
						intent.putExtra("tempo", _data.get((int)_position).get("token").toString());
						intent.setClass(getApplicationContext(), PreviewActivity.class);
						intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
						startActivity(intent);
					}
				});
				
				
				android.graphics.drawable.GradientDrawable IABHDBA = new android.graphics.drawable.GradientDrawable();
				IABHDBA.setColor(Color.parseColor("#ffffff"));
				IABHDBA.setCornerRadius(10f);
				fhoto.setClipToOutline(true);
				fhoto.setBackground(IABHDBA);
				
				
				android.graphics.drawable.GradientDrawable HGIJEDE = new android.graphics.drawable.GradientDrawable();
				HGIJEDE.setColor(Color.parseColor("#00000000"));
				HGIJEDE.setCornerRadius(15f);
				image_reply_message.setClipToOutline(true);
				image_reply_message.setBackground(HGIJEDE);
			} catch(Exception _e){
			}
			text_msg_chat.setClickable(true);
			android.text.util.Linkify.addLinks(text_msg_chat, android.text.util.Linkify.ALL);
			text_msg_chat.setLinkTextColor(Color.parseColor("#FF03A9F4"));
			text_msg_chat.setLinksClickable(true);
			
			return _view;
		}
	}
	
	@Deprecated
	public void showMessage(String _s) {
		Toast.makeText(getApplicationContext(), _s, Toast.LENGTH_SHORT).show();
	}
	
	@Deprecated
	public int getLocationX(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[0];
	}
	
	@Deprecated
	public int getLocationY(View _v) {
		int _location[] = new int[2];
		_v.getLocationInWindow(_location);
		return _location[1];
	}
	
	@Deprecated
	public int getRandom(int _min, int _max) {
		Random random = new Random();
		return random.nextInt(_max - _min + 1) + _min;
	}
	
	@Deprecated
	public ArrayList<Double> getCheckedItemPositionsToArray(ListView _list) {
		ArrayList<Double> _result = new ArrayList<Double>();
		SparseBooleanArray _arr = _list.getCheckedItemPositions();
		for (int _iIdx = 0; _iIdx < _arr.size(); _iIdx++) {
			if (_arr.valueAt(_iIdx))
			_result.add((double)_arr.keyAt(_iIdx));
		}
		return _result;
	}
	
	@Deprecated
	public float getDip(int _input) {
		return TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, _input, getResources().getDisplayMetrics());
	}
	
	@Deprecated
	public int getDisplayWidthPixels() {
		return getResources().getDisplayMetrics().widthPixels;
	}
	
	@Deprecated
	public int getDisplayHeightPixels() {
		return getResources().getDisplayMetrics().heightPixels;
	}
}
